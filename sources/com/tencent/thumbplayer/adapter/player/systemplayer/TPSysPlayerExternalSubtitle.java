package com.tencent.thumbplayer.adapter.player.systemplayer;

import android.text.TextUtils;
import com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerUtils;
import com.tencent.thumbplayer.api.TPSubtitleRenderModel;
import com.tencent.thumbplayer.core.common.TPMediaTrackInfo;
import com.tencent.thumbplayer.core.common.TPSubtitleFrame;
import com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback;
import com.tencent.thumbplayer.core.subtitle.TPNativeSubtitleRenderParams;
import com.tencent.thumbplayer.core.subtitle.TPSubtitleParser;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPThreadPool;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes15.dex */
public class TPSysPlayerExternalSubtitle implements ITPSysPlayerExternalSubtitle {
    private static final int SUB_POLL_INTV_MS = 200;
    private static final String TAG = "TPSysPlayerExternalSubtitle";
    private String mLastSubText;
    TPNativeSubtitleRenderParams mNativeSubtitleRenderParams;
    private ITPSysPlayerExternalSubtitle.IPlayPositionListener mPlayPosLis;
    private ITPSysPlayerExternalSubtitle.IOnSubTitleListener mSubLis;
    private ITPSysPlayerExternalSubtitle.IOnSubtitleErrorListener mSubtitleErrorLis;
    private TPSubtitleParser mTpSubParser;
    private ITPSysPlayerExternalSubtitle.IOnTrackSelectListener mTrackSelectLis;
    int mSubtitleType = 0;
    private Future<?> mSubPoll = null;
    private final Object mSubPollLock = new Object();
    private SubtitleState mState = SubtitleState.IDLE;

    public enum SubtitleState {
        IDLE,
        INITED,
        PREPARED,
        STOPED,
        ERROR
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSubtitleLoadResult(long j16) {
        if (this.mState != SubtitleState.INITED) {
            TPLogUtil.e(TAG, "prepare, illegalState, state:" + this.mState);
            return;
        }
        TPMediaTrackInfo[] trackInfo = this.mTpSubParser.getTrackInfo();
        if (trackInfo == null || trackInfo.length <= 0) {
            TPLogUtil.w(TAG, "prepare, err, trackInfos is empty.");
            this.mState = SubtitleState.ERROR;
            return;
        }
        if (trackInfo[0].trackType != 3) {
            this.mState = SubtitleState.ERROR;
            TPLogUtil.w(TAG, "prepare, err, track type not match.");
            return;
        }
        this.mTpSubParser.selectTrackAsync(0, j16);
        this.mState = SubtitleState.PREPARED;
        if (this.mSubtitleType == 0) {
            synchronized (this.mSubPollLock) {
                Future<?> future = this.mSubPoll;
                if (future != null) {
                    future.cancel(true);
                    this.mSubPoll = null;
                }
                this.mSubPoll = TPThreadPool.getInstance().obtainScheduledExecutorService().scheduleAtFixedRate(new Runnable() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSysPlayerExternalSubtitle.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TPSysPlayerExternalSubtitle.this.subPollFunc(0);
                    }
                }, 0L, 200L, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subPollFunc(int i16) {
        ITPSysPlayerExternalSubtitle.IPlayPositionListener iPlayPositionListener = this.mPlayPosLis;
        ITPSysPlayerExternalSubtitle.IOnSubTitleListener iOnSubTitleListener = this.mSubLis;
        if (iPlayPositionListener == null || iOnSubTitleListener == null) {
            TPLogUtil.w(TAG, "subPollFunc, posLis:" + iPlayPositionListener + ", subLis:" + iOnSubTitleListener);
            return;
        }
        long currentPosition = iPlayPositionListener.getCurrentPosition();
        if (currentPosition < 0) {
            TPLogUtil.w(TAG, "subPollFunc, cur position:" + currentPosition);
        } else {
            String subtitleText = this.mTpSubParser.getSubtitleText(currentPosition, i16);
            if (TextUtils.equals(this.mLastSubText, subtitleText)) {
                return;
            }
            this.mLastSubText = subtitleText;
            iOnSubTitleListener.onSubtitleInfo(new ITPSysPlayerExternalSubtitle.SubtitleData(subtitleText));
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void pauseAsync() {
        if (this.mState == SubtitleState.PREPARED) {
            TPLogUtil.i(TAG, "pauseAsync");
            this.mTpSubParser.pauseAsync();
        } else {
            TPLogUtil.e(TAG, "pauseAsync, illegalState, state:" + this.mState);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void prepare() {
        if (this.mState != SubtitleState.INITED) {
            TPLogUtil.e(TAG, "prepare, illegalState, state:" + this.mState);
            return;
        }
        TPLogUtil.i(TAG, "prepare.");
        this.mTpSubParser.init();
        this.mTpSubParser.loadAsync();
        TPNativeSubtitleRenderParams tPNativeSubtitleRenderParams = this.mNativeSubtitleRenderParams;
        if (tPNativeSubtitleRenderParams != null) {
            this.mTpSubParser.setRenderParams(tPNativeSubtitleRenderParams);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void release() {
        TPLogUtil.i(TAG, "release.");
        this.mPlayPosLis = null;
        this.mSubLis = null;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void reset() {
        TPLogUtil.i(TAG, "reset.");
        if (this.mState != SubtitleState.IDLE) {
            TPSubtitleParser tPSubtitleParser = this.mTpSubParser;
            if (tPSubtitleParser != null) {
                try {
                    tPSubtitleParser.stop();
                    this.mTpSubParser.unInit();
                } catch (Exception e16) {
                    TPLogUtil.e(TAG, e16);
                }
            }
            this.mTpSubParser = null;
        }
        synchronized (this.mSubPollLock) {
            Future<?> future = this.mSubPoll;
            if (future != null) {
                future.cancel(true);
                this.mSubPoll = null;
            }
        }
        this.mState = SubtitleState.IDLE;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setDataSource(String str, long j16) {
        setDataSource(str, null, j16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setOnSubTitleListener(ITPSysPlayerExternalSubtitle.IOnSubTitleListener iOnSubTitleListener) {
        this.mSubLis = iOnSubTitleListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setPlayerPositionListener(ITPSysPlayerExternalSubtitle.IPlayPositionListener iPlayPositionListener) {
        this.mPlayPosLis = iPlayPositionListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setSubtitleErrorListener(ITPSysPlayerExternalSubtitle.IOnSubtitleErrorListener iOnSubtitleErrorListener) {
        this.mSubtitleErrorLis = iOnSubtitleErrorListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setSubtitleRenderModel(TPSubtitleRenderModel tPSubtitleRenderModel) {
        TPNativeSubtitleRenderParams tPNativeSubtitleRenderParamsConvert2TPNativeSubtitleRenderParams = TPThumbPlayerUtils.convert2TPNativeSubtitleRenderParams(tPSubtitleRenderModel);
        this.mNativeSubtitleRenderParams = tPNativeSubtitleRenderParamsConvert2TPNativeSubtitleRenderParams;
        TPSubtitleParser tPSubtitleParser = this.mTpSubParser;
        if (tPSubtitleParser != null) {
            tPSubtitleParser.setRenderParams(tPNativeSubtitleRenderParamsConvert2TPNativeSubtitleRenderParams);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setSubtitleType(int i16) {
        this.mSubtitleType = i16;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setTrackSelectListener(ITPSysPlayerExternalSubtitle.IOnTrackSelectListener iOnTrackSelectListener) {
        this.mTrackSelectLis = iOnTrackSelectListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void startAsync() {
        if (this.mState == SubtitleState.PREPARED) {
            TPLogUtil.i(TAG, "startAsync");
            this.mTpSubParser.startAsync();
        } else {
            TPLogUtil.e(TAG, "startAsync, illegalState, state:" + this.mState);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void stop() {
        TPLogUtil.i(TAG, "stop.");
        SubtitleState subtitleState = this.mState;
        if (subtitleState == SubtitleState.INITED || subtitleState == SubtitleState.PREPARED || subtitleState == SubtitleState.ERROR) {
            TPSubtitleParser tPSubtitleParser = this.mTpSubParser;
            if (tPSubtitleParser != null) {
                try {
                    tPSubtitleParser.stop();
                    this.mTpSubParser.unInit();
                } catch (Exception e16) {
                    TPLogUtil.e(TAG, e16);
                }
            }
            this.mTpSubParser = null;
        }
        if (this.mSubtitleType == 0) {
            synchronized (this.mSubPollLock) {
                Future<?> future = this.mSubPoll;
                if (future != null) {
                    future.cancel(true);
                    this.mSubPoll = null;
                }
            }
        }
        this.mState = SubtitleState.STOPED;
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle
    public void setDataSource(String str, Map<String, String> map, final long j16) {
        if (this.mState != SubtitleState.IDLE) {
            TPLogUtil.e(TAG, "setDataSource, illegalState, state:" + this.mState);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            TPLogUtil.e(TAG, "setDataSource, illegal argument, url:" + str);
            return;
        }
        TPLogUtil.i(TAG, "setDataSource, url: " + str);
        if (this.mTpSubParser != null) {
            TPLogUtil.w(TAG, "setDataSource, mTpSubParser != null.");
            try {
                this.mTpSubParser.stop();
                this.mTpSubParser.unInit();
            } catch (Exception unused) {
            }
            this.mTpSubParser = null;
        }
        this.mTpSubParser = new TPSubtitleParser(str, map, new ITPSubtitleParserCallback() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSysPlayerExternalSubtitle.1
            @Override // com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback
            public long onGetCurrentPlayPositionMs() {
                if (TPSysPlayerExternalSubtitle.this.mPlayPosLis != null) {
                    return TPSysPlayerExternalSubtitle.this.mPlayPosLis.getCurrentPosition();
                }
                return 0L;
            }

            @Override // com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback
            public void onLoadResult(int i16) {
                TPLogUtil.i(TPSysPlayerExternalSubtitle.TAG, "onLoadResult, index:" + i16);
                TPSysPlayerExternalSubtitle.this.handleSubtitleLoadResult(j16);
            }

            @Override // com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback
            public void onSelectResult(int i16, long j17) {
                TPLogUtil.i(TPSysPlayerExternalSubtitle.TAG, "onSelectResult, errCode:" + i16 + ", selectOpaque:" + j17 + ", opaque =" + j16);
                if (i16 == 0 && TPSysPlayerExternalSubtitle.this.mTrackSelectLis != null) {
                    TPSysPlayerExternalSubtitle.this.mTrackSelectLis.onTrackSelectSuccess(j16);
                } else {
                    if (i16 == 0 || TPSysPlayerExternalSubtitle.this.mTrackSelectLis == null) {
                        return;
                    }
                    TPSysPlayerExternalSubtitle.this.mTrackSelectLis.onTrackSelectFailure(i16, j16);
                }
            }

            @Override // com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback
            public void onSubtitleError(int i16, int i17) {
                TPLogUtil.i(TPSysPlayerExternalSubtitle.TAG, "onSubtitleError, index:" + i16 + ", errorCode:" + i17);
                TPSysPlayerExternalSubtitle.this.mSubtitleErrorLis.onSubtitleError(i16, i17);
            }

            @Override // com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback
            public void onSubtitleFrame(TPSubtitleFrame tPSubtitleFrame) {
                TPLogUtil.i(TPSysPlayerExternalSubtitle.TAG, "onSubtitleFrame");
                if (TPSysPlayerExternalSubtitle.this.mSubLis != null) {
                    TPSysPlayerExternalSubtitle.this.mSubLis.onSubtitleFrameData(tPSubtitleFrame);
                }
            }

            @Override // com.tencent.thumbplayer.core.subtitle.ITPSubtitleParserCallback
            public void onSubtitleNote(String str2) {
                TPLogUtil.i(TPSysPlayerExternalSubtitle.TAG, "onSubtitleNote");
                if (TPSysPlayerExternalSubtitle.this.mSubLis != null) {
                    TPSysPlayerExternalSubtitle.this.mSubLis.onSubtitleNote(str2);
                }
            }
        }, this.mSubtitleType);
        this.mState = SubtitleState.INITED;
    }
}
