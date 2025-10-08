package com.tencent.thumbplayer.adapter.player.systemplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.media.TimedText;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBase;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener;
import com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerUtils;
import com.tencent.thumbplayer.api.TPAudioAttributes;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.api.TPCaptureParams;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.api.TPProgramInfo;
import com.tencent.thumbplayer.api.TPSubtitleData;
import com.tencent.thumbplayer.api.TPSubtitleFrameBuffer;
import com.tencent.thumbplayer.api.TPSubtitleRenderModel;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.caputure.TPSystemCapture;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import com.tencent.thumbplayer.core.common.TPSubtitleFrame;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGeneratorParams;
import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;
import com.tencent.thumbplayer.log.TPBaseLogger;
import com.tencent.thumbplayer.log.TPLoggerContext;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPThreadPool;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes15.dex */
public class TPSystemMediaPlayer implements ITPPlayerBase {
    private static final int RESET_TYPE_SEL_AUDIO_TRACK = 2;
    private static final int RESET_TYPE_SWITCH_URL = 1;
    private static final String TAG = "TPSystemMediaPlayer";
    private static final int TP_SYSTEM_PLAYER_INNER_RESTORE_STATE_ERR = -10004;
    private static final int TP_SYSTEM_PLAYER_INNER_SEL_TRACK_EXCEPTION = -10000;
    private static final int TP_SYSTEM_PLAYER_INNER_SEL_TRACK_NOT_SUPPORT = -10001;
    private static final int TP_SYSTEM_PLAYER_INNER_TRACK_INDEX_ERR = -10002;
    private static final int TP_SYSTEM_PLAYER_INNER_TRACK_TYPE_NOT_SUPPORT = -10003;
    private static final int mIntervalCheckBuffering = 400;
    private AssetFileDescriptor mAssetFd;
    private BufferCheck mBufferCheck;
    private Context mContext;
    private ITPSysPlayerExternalSubtitle mExtSub;
    private FileDescriptor mFd;
    private Map<String, String> mHeader;
    private InnerPlayerListener mInnerPlayerListener;
    private TPBaseLogger mLogger;
    private volatile MediaPlayer mMediaPlayer;
    private volatile PlayerState mMediaPlayerState;
    private ITPPlayerBaseListener.IOnCompletionListener mOnCompletionListener;
    private ITPPlayerBaseListener.IOnErrorListener mOnErrorListener;
    private ITPPlayerBaseListener.IOnInfoListener mOnInfoListener;
    private ITPPlayerBaseListener.IOnPreparedListener mOnPreparedListener;
    private ITPPlayerBaseListener.IOnSeekCompleteListener mOnSeekCompleteListener;
    private ITPPlayerBaseListener.IOnSubtitleDataListener mOnSubtitleDataListener;
    private ITPPlayerBaseListener.IOnSubtitleFrameOutListener mOnSubtitleFrameOutListener;
    private ITPPlayerBaseListener.IOnVideoSizeChangedListener mOnVideoSizeChangedListener;
    private volatile PlayerState mState;
    private Object mSurfaceObj;
    private TPSystemCapture mTpSystemCapture;
    private String mUrl;
    private boolean mIsLoopback = false;
    private long mLoopStartPositionMs = 0;
    private long mLoopEndPositionMs = 0;
    private boolean mMute = false;
    private float mAudioGain = 1.0f;
    private float mPlaySpeed = 1.0f;
    private int mStartPositionMs = 0;
    private long mSkipEndPositionMs = -1;
    private boolean mIsLive = false;
    private long mCgiDuration = -1;
    private int mCgiVideoHeight = -1;
    private int mCgiVideoWidth = -1;
    private TPAudioAttributes mAttributes = null;
    private boolean mIsAllowCheckBuffingByPosition = true;
    private Future<?> mCheckPrepareTimeoutTask = null;
    private final Object mCheckPrepareTimeoutLock = new Object();
    private long mIntervalCheckPreparingTimeOut = 25000;
    private final Object mCheckBuffingTimerLock = new Object();
    private int mCheckBufferFrequent = 3;
    private int mCheckBufferTimeroutFrequent = 30;
    private final Object mCheckBufferTimerOutByInfoLock = new Object();
    private Future<?> mCheckBufferTimeOutBySystemInfoTimer = null;
    private boolean mIsNotSeekable = false;
    private boolean mSuspend = false;
    private long mBaseDuration = 0;
    private long mLastCheckPos = -1;
    private int mVideoWidth = 0;
    private int mVideoHeight = 0;
    private volatile boolean mIsBuffering = false;
    private int mcheckBufferPosNoChangeCount = 0;
    private int mSelectSubtitleIndex = -1;
    private int mCurAudioTrackIndex = 0;
    private int mCurSubTrackIndex = -1;
    private int mCurInnerAudioTrackIndex = -1;
    private List<ExternalTrackInfo> mAudioTrackInfo = new ArrayList();
    private List<ExternalTrackInfo> mSubTrackInfo = new ArrayList();
    private long mPosChangeCount = 0;
    private ResetActionInfo mLastestAction = null;
    private MediaPlayer.OnTimedTextListener mOnTimedTextListener = new MediaPlayer.OnTimedTextListener() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.8
        @Override // android.media.MediaPlayer.OnTimedTextListener
        public void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
            if (TPSystemMediaPlayer.this.mOnSubtitleDataListener != null) {
                TPSubtitleData tPSubtitleData = new TPSubtitleData();
                tPSubtitleData.subtitleData = timedText != null ? timedText.getText() : "";
                tPSubtitleData.trackIndex = TPSystemMediaPlayer.this.mSelectSubtitleIndex;
                tPSubtitleData.startPositionMs = TPSystemMediaPlayer.this.getCurrentPositionMs();
                TPSystemMediaPlayer.this.mOnSubtitleDataListener.onSubtitleData(tPSubtitleData);
            }
        }
    };

    public static class BufferCheck {
        boolean mCheckAbort;
        Future<?> mCheckBuffingTimer;

        private BufferCheck() {
        }
    }

    public static class ExternalTrackInfo {
        public Map<String, String> httpHeader;
        public TPTrackInfo info;
        public List<TPOptionalParam> paramData;
        public String url;

        private ExternalTrackInfo() {
            this.url = "";
        }
    }

    /* loaded from: classes10.dex */
    public static class HookCallback implements Handler.Callback {
        private Handler impl;

        public HookCallback(Handler handler) {
            this.impl = handler;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                this.impl.handleMessage(message);
                return true;
            } catch (Exception e16) {
                TPLogUtil.e(TPSystemMediaPlayer.TAG, "mediaPlayerExceptionHook, HookCallback, " + Log.getStackTraceString(e16));
                return true;
            }
        }
    }

    public class InnerPlayerListener implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnBufferingUpdateListener {
        private InnerPlayerListener() {
        }

        private int heightToCgiHeight(int i16) {
            return TPSystemMediaPlayer.this.mCgiVideoHeight > 0 ? TPSystemMediaPlayer.this.mCgiVideoHeight : i16;
        }

        private int widthToCgiWidth(int i16) {
            return TPSystemMediaPlayer.this.mCgiVideoWidth > 0 ? TPSystemMediaPlayer.this.mCgiVideoWidth : i16;
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i16) {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (TPSystemMediaPlayer.this.mIsLive) {
                TPSystemMediaPlayer.this.mLogger.warn("onCompletion, unknown err.");
                return;
            }
            TPSystemMediaPlayer.this.mLogger.info("onCompletion.");
            TPSystemMediaPlayer.this.mMediaPlayerState = PlayerState.COMPLETE;
            TPSystemMediaPlayer.this.destroyCheckBuffingTimer();
            ITPPlayerBaseListener.IOnCompletionListener iOnCompletionListener = TPSystemMediaPlayer.this.mOnCompletionListener;
            if (iOnCompletionListener != null) {
                iOnCompletionListener.onCompletion();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
        @Override // android.media.MediaPlayer.OnErrorListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onError(android.media.MediaPlayer r11, int r12, int r13) throws java.lang.IllegalStateException {
            /*
                r10 = this;
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$600(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r0 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.COMPLETE
                r1 = 1
                if (r11 == r0) goto L97
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$600(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r0 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.STOPPED
                if (r11 == r0) goto L97
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$600(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r0 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.RELEASE
                if (r11 == r0) goto L97
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$600(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r0 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.IDLE
                if (r11 == r0) goto L97
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$600(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r0 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.ERROR
                if (r11 != r0) goto L34
                goto L97
            L34:
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.log.TPBaseLogger r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$400(r11)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "onError, what: "
                r2.<init>(r3)
                r2.append(r12)
                java.lang.String r3 = ", extra: "
                r2.append(r3)
                r2.append(r13)
                java.lang.String r2 = r2.toString()
                r11.info(r2)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$1100(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$2300(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$602(r11, r0)
                r11 = -1010(0xfffffffffffffc0e, float:NaN)
                r0 = 2000(0x7d0, float:2.803E-42)
                if (r13 == r11) goto L7e
                r11 = -1007(0xfffffffffffffc11, float:NaN)
                if (r13 == r11) goto L7e
                r11 = -110(0xffffffffffffff92, float:NaN)
                r2 = 2001(0x7d1, float:2.804E-42)
                if (r13 == r11) goto L7c
                switch(r13) {
                    case -1005: goto L7c;
                    case -1004: goto L7c;
                    case -1003: goto L7c;
                    default: goto L75;
                }
            L75:
                if (r12 == r1) goto L7e
                r11 = 100
                if (r12 == r11) goto L7c
                goto L7e
            L7c:
                r4 = r2
                goto L7f
            L7e:
                r4 = r0
            L7f:
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$1000(r11)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener$IOnErrorListener r3 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$1200(r11)
                if (r3 == 0) goto L96
                int r5 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$800(r12)
                long r6 = (long) r13
                r8 = 0
                r3.onError(r4, r5, r6, r8)
            L96:
                return r1
            L97:
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.log.TPBaseLogger r11 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$400(r11)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "onError, illegal state:"
                r0.<init>(r2)
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer r2 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.this
                com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r2 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.access$600(r2)
                r0.append(r2)
                java.lang.String r2 = ", what:"
                r0.append(r2)
                r0.append(r12)
                java.lang.String r12 = ", extra:"
                r0.append(r12)
                r0.append(r13)
                java.lang.String r12 = r0.toString()
                r11.info(r12)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.InnerPlayerListener.onError(android.media.MediaPlayer, int, int):boolean");
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i16, int i17) {
            int i18;
            TPSystemMediaPlayer.this.mLogger.info("mediaplayer, onInfo. what:" + i16 + ", extra:" + i17);
            if (i16 != 3) {
                if (i16 == 801) {
                    TPSystemMediaPlayer.this.mIsNotSeekable = true;
                } else if (i16 == 701) {
                    i18 = 200;
                } else if (i16 == 702) {
                    i18 = 201;
                }
                i18 = -1;
            } else {
                i18 = 106;
            }
            if (i18 != -1) {
                if (200 == i18 || 201 == i18) {
                    if (!TPSystemMediaPlayer.this.isAllowCheckBufferByPosition()) {
                        if (200 == i18) {
                            TPSystemMediaPlayer.this.mIsBuffering = true;
                            TPSystemMediaPlayer.this.startCheckBufferTimeOutByInfo();
                        } else {
                            TPSystemMediaPlayer.this.mIsBuffering = false;
                            TPSystemMediaPlayer.this.destroyCheckBufferTimeOutByInfo();
                        }
                        if (TPSystemMediaPlayer.this.mOnInfoListener != null) {
                            TPSystemMediaPlayer.this.mOnInfoListener.onInfo(i18, 0L, 0L, null);
                        }
                    }
                } else if (TPSystemMediaPlayer.this.mOnInfoListener != null) {
                    TPSystemMediaPlayer.this.mOnInfoListener.onInfo(i18, 0L, 0L, null);
                }
            }
            if (i18 == 106) {
                int iWidthToCgiWidth = widthToCgiWidth(mediaPlayer.getVideoWidth());
                int iHeightToCgiHeight = heightToCgiHeight(mediaPlayer.getVideoHeight());
                if ((iHeightToCgiHeight != TPSystemMediaPlayer.this.mVideoHeight || iWidthToCgiWidth != TPSystemMediaPlayer.this.mVideoWidth) && iHeightToCgiHeight > 0 && iWidthToCgiWidth > 0) {
                    TPSystemMediaPlayer.this.mVideoHeight = iHeightToCgiHeight;
                    TPSystemMediaPlayer.this.mVideoWidth = iWidthToCgiWidth;
                    if (TPSystemMediaPlayer.this.mOnVideoSizeChangedListener != null) {
                        TPSystemMediaPlayer.this.mOnVideoSizeChangedListener.onVideoSizeChanged(TPSystemMediaPlayer.this.mVideoWidth, TPSystemMediaPlayer.this.mVideoHeight);
                    }
                }
            }
            return true;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (TPSystemMediaPlayer.this.mState != PlayerState.PREPARING) {
                TPSystemMediaPlayer.this.mLogger.info("onPrepared() is called in a wrong situation, mState = " + TPSystemMediaPlayer.this.mState);
                return;
            }
            TPSystemMediaPlayer.this.mMediaPlayerState = PlayerState.PREPARED;
            long duration = TPSystemMediaPlayer.this.mMediaPlayer.getDuration();
            if (duration <= 0) {
                TPSystemMediaPlayer.this.mIsNotSeekable = true;
            }
            TPSystemMediaPlayer.this.mLogger.info("onPrepared() , mStartPositionMs=" + TPSystemMediaPlayer.this.mStartPositionMs + ", duration:" + duration + ", mIsLive:" + TPSystemMediaPlayer.this.mIsLive);
            TPSystemMediaPlayer.this.destroyCheckPrepareTimeoutTimer();
            TPSystemMediaPlayer.this.playerResetEnd();
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) throws IllegalStateException {
            if (TPSystemMediaPlayer.this.mMediaPlayer == null) {
                return;
            }
            TPSystemMediaPlayer.this.mLogger.info("onSeekComplete().");
            PlayerState playerState = TPSystemMediaPlayer.this.mState;
            PlayerState playerState2 = PlayerState.STARTED;
            if (playerState == playerState2 && TPSystemMediaPlayer.this.mMediaPlayerState == PlayerState.COMPLETE) {
                TPSystemMediaPlayer.this.mState = playerState2;
                TPSystemMediaPlayer.this.mMediaPlayerState = playerState2;
                TPSystemMediaPlayer.this.mMediaPlayer.start();
            }
            if (PlayerState.PREPARED == TPSystemMediaPlayer.this.mState || TPSystemMediaPlayer.this.mOnSeekCompleteListener == null) {
                return;
            }
            TPSystemMediaPlayer.this.mOnSeekCompleteListener.onSeekComplete();
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i16, int i17) {
            if (i16 == 0 || i17 == 0) {
                TPSystemMediaPlayer.this.mLogger.error("onVideoSizeChanged() size error, width:" + i16 + " height:" + i17);
                return;
            }
            int iWidthToCgiWidth = widthToCgiWidth(i16);
            int iHeightToCgiHeight = heightToCgiHeight(i17);
            try {
                if ((iWidthToCgiWidth != TPSystemMediaPlayer.this.mVideoWidth || iHeightToCgiHeight != TPSystemMediaPlayer.this.mVideoHeight) && iHeightToCgiHeight > 0 && iWidthToCgiWidth > 0) {
                    TPSystemMediaPlayer.this.mOnVideoSizeChangedListener.onVideoSizeChanged(iWidthToCgiWidth, iHeightToCgiHeight);
                }
            } catch (Exception e16) {
                TPSystemMediaPlayer.this.mLogger.warn(e16.toString());
            }
            TPSystemMediaPlayer.this.mVideoWidth = iWidthToCgiWidth;
            TPSystemMediaPlayer.this.mVideoHeight = iHeightToCgiHeight;
            TPSystemMediaPlayer.this.mLogger.info("onVideoSizeChanged(), width:" + iWidthToCgiWidth + " height:" + iHeightToCgiHeight);
        }
    }

    public enum PlayerState {
        IDLE,
        INITIALIZED,
        PREPARING,
        PREPARED,
        STARTED,
        PAUSED,
        STOPPED,
        COMPLETE,
        ERROR,
        RELEASE
    }

    public static class ResetActionInfo {
        int externalAudioTrackIndex;
        int innerAudioTrackIndex;
        int innerSubtitleTrackIndex;
        int mResetType;
        long opaque;
        long position;
        PlayerState state;
        String url;

        private ResetActionInfo() {
        }
    }

    public TPSystemMediaPlayer(Context context, TPLoggerContext tPLoggerContext) {
        this.mLogger = new TPBaseLogger(tPLoggerContext, TAG);
        this.mContext = context;
        this.mInnerPlayerListener = new InnerPlayerListener();
        ExternalTrackInfo externalTrackInfo = new ExternalTrackInfo();
        TPTrackInfo tPTrackInfo = new TPTrackInfo();
        externalTrackInfo.info = tPTrackInfo;
        tPTrackInfo.isSelected = true;
        tPTrackInfo.name = "audio_1";
        this.mAudioTrackInfo.add(externalTrackInfo);
        initMediaPlayer();
        TPSysPlayerExternalSubtitle tPSysPlayerExternalSubtitle = new TPSysPlayerExternalSubtitle();
        this.mExtSub = tPSysPlayerExternalSubtitle;
        tPSysPlayerExternalSubtitle.setOnSubTitleListener(new ITPSysPlayerExternalSubtitle.IOnSubTitleListener() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.1
            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnSubTitleListener
            public void onEventInfo() {
            }

            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnSubTitleListener
            public void onSubtitleFrameData(TPSubtitleFrame tPSubtitleFrame) {
                TPSubtitleFrameBuffer tPSubtitleFrameBufferConvert2TPSubtitleFrameBuffer = TPThumbPlayerUtils.convert2TPSubtitleFrameBuffer(tPSubtitleFrame);
                ITPPlayerBaseListener.IOnSubtitleFrameOutListener iOnSubtitleFrameOutListener = TPSystemMediaPlayer.this.mOnSubtitleFrameOutListener;
                if (iOnSubtitleFrameOutListener != null) {
                    iOnSubtitleFrameOutListener.onSubtitleFrameOut(tPSubtitleFrameBufferConvert2TPSubtitleFrameBuffer);
                }
            }

            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnSubTitleListener
            public void onSubtitleInfo(ITPSysPlayerExternalSubtitle.SubtitleData subtitleData) {
                TPSubtitleData tPSubtitleData = new TPSubtitleData();
                tPSubtitleData.subtitleData = subtitleData.text;
                ITPPlayerBaseListener.IOnSubtitleDataListener iOnSubtitleDataListener = TPSystemMediaPlayer.this.mOnSubtitleDataListener;
                if (iOnSubtitleDataListener != null) {
                    iOnSubtitleDataListener.onSubtitleData(tPSubtitleData);
                }
            }

            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnSubTitleListener
            public void onSubtitleNote(String str) {
                TPSystemMediaPlayer.this.mLogger.info("onSubtitleNote, " + str);
                ITPPlayerBaseListener.IOnInfoListener iOnInfoListener = TPSystemMediaPlayer.this.mOnInfoListener;
                if (iOnInfoListener != null) {
                    iOnInfoListener.onInfo(506, 0L, 0L, str);
                }
            }
        });
        this.mExtSub.setPlayerPositionListener(new ITPSysPlayerExternalSubtitle.IPlayPositionListener() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.2
            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IPlayPositionListener
            public long getCurrentPosition() {
                if (TPSystemMediaPlayer.this.mState == PlayerState.PAUSED || TPSystemMediaPlayer.this.mState == PlayerState.STARTED) {
                    return TPSystemMediaPlayer.this.getCurrentPositionMs();
                }
                return -1L;
            }
        });
        this.mExtSub.setTrackSelectListener(new ITPSysPlayerExternalSubtitle.IOnTrackSelectListener() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.3
            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnTrackSelectListener
            public void onTrackSelectFailure(int i16, long j16) {
                if (TPSystemMediaPlayer.this.mOnInfoListener != null) {
                    TPSystemMediaPlayer.this.mOnInfoListener.onInfo(4, 2000L, TPSystemMediaPlayer.formatErrorCode(i16), Long.valueOf(j16));
                }
            }

            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnTrackSelectListener
            public void onTrackSelectSuccess(long j16) {
                if (TPSystemMediaPlayer.this.mState == PlayerState.STARTED) {
                    TPSystemMediaPlayer.this.mExtSub.startAsync();
                }
                if (TPSystemMediaPlayer.this.mOnInfoListener != null) {
                    TPSystemMediaPlayer.this.mOnInfoListener.onInfo(4, 1000L, 0L, Long.valueOf(j16));
                }
            }
        });
        this.mExtSub.setSubtitleErrorListener(new ITPSysPlayerExternalSubtitle.IOnSubtitleErrorListener() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.4
            @Override // com.tencent.thumbplayer.adapter.player.systemplayer.ITPSysPlayerExternalSubtitle.IOnSubtitleErrorListener
            public void onSubtitleError(int i16, int i17) {
                if (TPSystemMediaPlayer.this.mOnInfoListener != null) {
                    TPSystemMediaPlayer.this.mOnInfoListener.onInfo(254, i16, i17, null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBuffingEvent() throws IllegalStateException {
        long currentPositionMs = getCurrentPositionMs();
        long j16 = this.mLastCheckPos;
        this.mLastCheckPos = currentPositionMs;
        if (this.mState != PlayerState.STARTED) {
            if (this.mState == PlayerState.PAUSED && this.mIsBuffering) {
                this.mLogger.info("checkBuffingEvent, pause state and send end buffering");
                this.mIsBuffering = false;
                this.mcheckBufferPosNoChangeCount = 0;
                ITPPlayerBaseListener.IOnInfoListener iOnInfoListener = this.mOnInfoListener;
                if (iOnInfoListener != null) {
                    iOnInfoListener.onInfo(201, 0L, 0L, null);
                    return;
                }
                return;
            }
            return;
        }
        if (this.mIsLoopback) {
            long j17 = this.mLoopEndPositionMs;
            if (j17 > 0 && currentPositionMs >= j17 && !this.mIsNotSeekable) {
                this.mLogger.info("checkBuffingEvent, loopback skip end, curPosition:" + currentPositionMs + ", mLoopStartPositionMs:" + this.mLoopStartPositionMs);
                this.mMediaPlayer.seekTo((int) this.mLoopStartPositionMs);
            }
        } else if (this.mSkipEndPositionMs > 0 && currentPositionMs >= getDurationMs() - this.mSkipEndPositionMs) {
            this.mLogger.info("checkBuffingEvent, skip end, mBaseDuration: " + this.mBaseDuration + ", curPosition:" + currentPositionMs + ", mSkipEndMilsec:" + this.mSkipEndPositionMs);
            this.mState = PlayerState.COMPLETE;
            mediaPlayerStopAndRelease();
            destroyCheckBuffingTimer();
            ITPPlayerBaseListener.IOnCompletionListener iOnCompletionListener = this.mOnCompletionListener;
            if (iOnCompletionListener != null) {
                iOnCompletionListener.onCompletion();
                return;
            }
            return;
        }
        if (currentPositionMs != j16) {
            this.mPosChangeCount++;
        }
        if (currentPositionMs != j16 || currentPositionMs <= 0) {
            if (this.mIsBuffering) {
                this.mLogger.info("checkBuffingEvent, position change, send end buffering");
                ITPPlayerBaseListener.IOnInfoListener iOnInfoListener2 = this.mOnInfoListener;
                if (iOnInfoListener2 != null) {
                    iOnInfoListener2.onInfo(201, currentPositionMs, this.mBaseDuration, Long.valueOf(this.mPosChangeCount));
                }
            }
            this.mIsBuffering = false;
            this.mcheckBufferPosNoChangeCount = 0;
            return;
        }
        int i16 = this.mcheckBufferPosNoChangeCount + 1;
        this.mcheckBufferPosNoChangeCount = i16;
        if (i16 >= this.mCheckBufferFrequent && !this.mIsBuffering) {
            this.mIsBuffering = true;
            this.mLogger.info("checkBuffingEvent, position no change,send start buffering");
            ITPPlayerBaseListener.IOnInfoListener iOnInfoListener3 = this.mOnInfoListener;
            if (iOnInfoListener3 != null) {
                iOnInfoListener3.onInfo(200, currentPositionMs, this.mBaseDuration, Long.valueOf(this.mPosChangeCount));
            }
        }
        if (this.mcheckBufferPosNoChangeCount >= this.mCheckBufferTimeroutFrequent) {
            this.mLogger.error("checkBuffingEvent post error");
            this.mState = PlayerState.ERROR;
            mediaPlayerStopAndRelease();
            this.mIsBuffering = false;
            destroyCheckBuffingTimer();
            ITPPlayerBaseListener.IOnErrorListener iOnErrorListener = this.mOnErrorListener;
            if (iOnErrorListener != null) {
                iOnErrorListener.onError(2001, formatErrorCode(-110), 0L, 0L);
            }
        }
    }

    private void deselectSubTrack(int i16, long j16) {
        this.mLogger.info("deselectSubTrack, trackIndex:" + i16 + ", opaque:" + j16);
        this.mExtSub.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void destroyCheckBufferTimeOutByInfo() {
        synchronized (this.mCheckBufferTimerOutByInfoLock) {
            Future<?> future = this.mCheckBufferTimeOutBySystemInfoTimer;
            if (future != null) {
                future.cancel(true);
                this.mCheckBufferTimeOutBySystemInfoTimer = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void destroyCheckBuffingTimer() {
        synchronized (this.mCheckBuffingTimerLock) {
            BufferCheck bufferCheck = this.mBufferCheck;
            if (bufferCheck != null) {
                bufferCheck.mCheckAbort = true;
                Future<?> future = bufferCheck.mCheckBuffingTimer;
                if (future != null) {
                    future.cancel(true);
                }
                this.mBufferCheck.mCheckBuffingTimer = null;
                this.mBufferCheck = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void destroyCheckPrepareTimeoutTimer() {
        synchronized (this.mCheckPrepareTimeoutLock) {
            Future<?> future = this.mCheckPrepareTimeoutTask;
            if (future != null) {
                future.cancel(true);
                this.mCheckPrepareTimeoutTask = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int formatErrorCode(int i16) {
        long j16 = i16 < 0 ? 10000000 - i16 : 10000000 + i16;
        if (j16 >= 2147483647L) {
            j16 = 2147483647L;
        }
        return (int) j16;
    }

    private void handleDataSource(int i16) {
        if (i16 <= 0) {
            return;
        }
        ExternalTrackInfo externalTrackInfo = this.mAudioTrackInfo.get(i16);
        ITPPlayerBaseListener.IOnInfoListener iOnInfoListener = this.mOnInfoListener;
        if (iOnInfoListener != null) {
            TPPlayerMsg.TPAudioTrackInfo tPAudioTrackInfo = new TPPlayerMsg.TPAudioTrackInfo();
            tPAudioTrackInfo.audioTrackUrl = externalTrackInfo.url;
            tPAudioTrackInfo.paramData = externalTrackInfo.paramData;
            this.mLogger.info("handleDataSource, audioTrack url:" + tPAudioTrackInfo.audioTrackUrl);
            iOnInfoListener.onInfo(1011, 0L, 0L, tPAudioTrackInfo);
        }
    }

    private void handleSetDataSourceWithAfd(AssetFileDescriptor assetFileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        this.mMediaPlayer.setDataSource(assetFileDescriptor);
    }

    private void initMediaPlayer() {
        this.mMediaPlayer = mediaPlayerCreate();
        PlayerState playerState = PlayerState.IDLE;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAllowCheckBufferByPosition() {
        if (this.mIsLive) {
            return false;
        }
        return this.mIsAllowCheckBuffingByPosition;
    }

    private boolean isValidRelease(PlayerState playerState) {
        return playerState != PlayerState.RELEASE;
    }

    private boolean isValidStop(PlayerState playerState) {
        return playerState == PlayerState.PREPARED || playerState == PlayerState.STARTED || playerState == PlayerState.PAUSED;
    }

    private MediaPlayer mediaPlayerCreate() {
        TPMediaPlayer tPMediaPlayer = new TPMediaPlayer();
        tPMediaPlayer.setOnPreparedListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnCompletionListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnErrorListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnInfoListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnBufferingUpdateListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnSeekCompleteListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnVideoSizeChangedListener(this.mInnerPlayerListener);
        tPMediaPlayer.setOnTimedTextListener(this.mOnTimedTextListener);
        return tPMediaPlayer;
    }

    private void mediaPlayerExceptionHook(MediaPlayer mediaPlayer) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = MediaPlayer.class.getDeclaredField("mEventHandler");
            declaredField.setAccessible(true);
            Handler handler = (Handler) declaredField.get(mediaPlayer);
            Field declaredField2 = Handler.class.getDeclaredField("mCallback");
            declaredField2.setAccessible(true);
            if (((Handler.Callback) declaredField2.get(handler)) == null) {
                declaredField2.set(handler, new HookCallback(handler));
            }
        } catch (Exception e16) {
            this.mLogger.error("mediaPlayerExceptionHook, " + Log.getStackTraceString(e16));
        }
    }

    private void mediaPlayerRelease() {
        if (isValidRelease(this.mMediaPlayerState)) {
            this.mMediaPlayerState = PlayerState.RELEASE;
            this.mLogger.info("MediaPlayer release.");
            this.mMediaPlayer.release();
        }
    }

    private void mediaPlayerReset() throws IllegalStateException {
        destroyCheckPrepareTimeoutTimer();
        destroyCheckBuffingTimer();
        destroyCheckBufferTimeOutByInfo();
        mediaPlayerStopAndRelease();
        this.mMediaPlayer = new TPMediaPlayer();
        this.mMediaPlayer.setOnPreparedListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnCompletionListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnErrorListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnInfoListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnBufferingUpdateListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnSeekCompleteListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnVideoSizeChangedListener(this.mInnerPlayerListener);
        this.mMediaPlayer.setOnTimedTextListener(this.mOnTimedTextListener);
        if (this.mMute) {
            this.mMediaPlayer.setVolume(0.0f, 0.0f);
        } else if (this.mAudioGain != 1.0f) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            float f16 = this.mAudioGain;
            mediaPlayer.setVolume(f16, f16);
        }
        float f17 = this.mPlaySpeed;
        if (f17 != 1.0d) {
            setPlaySpeedRatio(f17);
        }
        if (this.mIsLoopback) {
            this.mMediaPlayer.setLooping(this.mIsLoopback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mediaPlayerStopAndRelease() throws IllegalStateException {
        unRegisterListener();
        mediaPlayerstop();
        mediaPlayerRelease();
    }

    private void mediaPlayerstop() throws IllegalStateException {
        if (isValidStop(this.mMediaPlayerState)) {
            this.mMediaPlayerState = PlayerState.STOPPED;
            this.mLogger.info("MediaPlayer stop.");
            this.mMediaPlayer.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void playerResetEnd() {
        ResetActionInfo resetActionInfo = this.mLastestAction;
        this.mLogger.info("playerResetEnd, actionInfo:" + resetActionInfo + ", mSuspend:" + this.mSuspend);
        if (resetActionInfo == null || !this.mSuspend) {
            if (this.mStartPositionMs > 0 && !this.mIsNotSeekable) {
                this.mLogger.info("onPrepared(), and seekto:" + this.mStartPositionMs);
                try {
                    this.mMediaPlayer.seekTo(this.mStartPositionMs);
                } catch (Exception e16) {
                    this.mLogger.printException(e16);
                }
            }
            this.mState = PlayerState.PREPARED;
            ITPPlayerBaseListener.IOnPreparedListener iOnPreparedListener = this.mOnPreparedListener;
            if (iOnPreparedListener != null) {
                iOnPreparedListener.onPrepared();
            }
            return;
        }
        ITPPlayerBaseListener.IOnInfoListener iOnInfoListener = this.mOnInfoListener;
        int i16 = resetActionInfo.mResetType == 1 ? 3 : 4;
        if (iOnInfoListener != null) {
            iOnInfoListener.onInfo(i16, 1000L, 0L, Long.valueOf(resetActionInfo.opaque));
        }
        if (resetActionInfo.innerAudioTrackIndex > 0) {
            this.mMediaPlayer.selectTrack(resetActionInfo.innerAudioTrackIndex);
        }
        if (resetActionInfo.innerSubtitleTrackIndex > 0) {
            this.mMediaPlayer.selectTrack(resetActionInfo.innerSubtitleTrackIndex);
        }
        if (resetActionInfo.position > 0 && !this.mIsNotSeekable) {
            this.mLogger.info("playerResetEnd, onPrepared(), and seek to:" + resetActionInfo.position);
            try {
                this.mMediaPlayer.seekTo((int) resetActionInfo.position);
            } catch (Exception e17) {
                this.mLogger.printException(e17);
            }
        }
        this.mLogger.info("playerResetEnd, restore state:" + resetActionInfo.state);
        PlayerState playerState = resetActionInfo.state;
        if (playerState == PlayerState.IDLE || playerState == PlayerState.INITIALIZED || playerState == PlayerState.PREPARING) {
            this.mState = PlayerState.PREPARED;
            ITPPlayerBaseListener.IOnPreparedListener iOnPreparedListener2 = this.mOnPreparedListener;
            if (iOnPreparedListener2 != null) {
                iOnPreparedListener2.onPrepared();
            }
        } else if (playerState == PlayerState.PREPARED || playerState == PlayerState.PAUSED) {
            this.mState = playerState;
        } else {
            PlayerState playerState2 = PlayerState.STARTED;
            if (playerState == playerState2) {
                this.mLogger.info("playerResetEnd,  MediaPlayer.start().");
                this.mMediaPlayer.start();
                this.mState = resetActionInfo.state;
                this.mMediaPlayerState = playerState2;
                startCheckBufferingTimer();
            } else {
                this.mLogger.error("illegal state, state:" + resetActionInfo.state);
                this.mState = PlayerState.ERROR;
                mediaPlayerStopAndRelease();
                ITPPlayerBaseListener.IOnErrorListener iOnErrorListener = this.mOnErrorListener;
                if (iOnErrorListener != null) {
                    iOnErrorListener.onError(2000, formatErrorCode(TP_SYSTEM_PLAYER_INNER_RESTORE_STATE_ERR), 0L, 0L);
                }
            }
        }
        this.mSuspend = false;
        this.mLastestAction = null;
        return;
    }

    private synchronized void playerResetStart(ResetActionInfo resetActionInfo) {
        int i16;
        String str = resetActionInfo.url;
        resetActionInfo.position = getCurrentPositionMs();
        resetActionInfo.state = this.mState;
        resetActionInfo.innerAudioTrackIndex = this.mCurInnerAudioTrackIndex;
        resetActionInfo.innerSubtitleTrackIndex = this.mSelectSubtitleIndex;
        this.mLogger.info("playerResetStart, pos:" + resetActionInfo.position + ", state:" + resetActionInfo.state);
        this.mSuspend = true;
        mediaPlayerReset();
        this.mMediaPlayerState = PlayerState.IDLE;
        if (this.mFd != null) {
            this.mMediaPlayer.setDataSource(this.mFd);
        } else {
            AssetFileDescriptor assetFileDescriptor = this.mAssetFd;
            if (assetFileDescriptor != null) {
                handleSetDataSourceWithAfd(assetFileDescriptor);
            } else {
                handleDataSource(resetActionInfo.externalAudioTrackIndex);
                Map<String, String> map = this.mHeader;
                if (map == null || map.isEmpty()) {
                    this.mMediaPlayer.setDataSource(str);
                } else {
                    this.mMediaPlayer.setDataSource(this.mContext, Uri.parse(str), this.mHeader);
                }
            }
        }
        this.mMediaPlayerState = PlayerState.INITIALIZED;
        Object obj = this.mSurfaceObj;
        if (obj == null) {
            this.mMediaPlayer.setDisplay(null);
        } else if (obj instanceof SurfaceHolder) {
            this.mMediaPlayer.setDisplay((SurfaceHolder) this.mSurfaceObj);
        } else if (obj instanceof Surface) {
            this.mMediaPlayer.setSurface((Surface) this.mSurfaceObj);
        }
        ResetActionInfo resetActionInfo2 = this.mLastestAction;
        if (resetActionInfo2 != null && (i16 = resetActionInfo2.mResetType) != resetActionInfo.mResetType) {
            ITPPlayerBaseListener.IOnInfoListener iOnInfoListener = this.mOnInfoListener;
            int i17 = i16 == 1 ? 3 : 4;
            if (iOnInfoListener != null) {
                iOnInfoListener.onInfo(i17, resetActionInfo2.opaque, 0L, null);
            }
            resetActionInfo.state = resetActionInfo2.state;
            resetActionInfo.position = resetActionInfo2.position;
        }
        this.mLastestAction = resetActionInfo;
        PlayerState playerState = resetActionInfo.state;
        if (playerState == PlayerState.PREPARING || playerState == PlayerState.PREPARED || playerState == PlayerState.STARTED || playerState == PlayerState.PAUSED) {
            prepareAsync();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void seekToComm(android.media.MediaPlayer r4, int r5, @com.tencent.thumbplayer.api.TPCommonEnum.TPSeekMode int r6) throws java.lang.IllegalStateException {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 >= r1) goto L22
            com.tencent.thumbplayer.log.TPBaseLogger r6 = r3.mLogger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "os ver is too low, current sdk int:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", is less than 26, use seekTo(int positionMs) instead"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.info(r0)
            r4.seekTo(r5)
            return
        L22:
            r0 = 1
            r1 = 0
            if (r6 != r0) goto L28
        L26:
            r0 = r1
            goto L30
        L28:
            r2 = 2
            if (r6 != r2) goto L2c
            goto L30
        L2c:
            r0 = 3
            if (r6 != r0) goto L26
            r0 = r2
        L30:
            long r1 = (long) r5
            r4.seekTo(r1, r0)     // Catch: java.lang.Exception -> L35
            goto L4f
        L35:
            r6 = move-exception
            com.tencent.thumbplayer.log.TPBaseLogger r0 = r3.mLogger
            r0.printException(r6)
            com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r6 = r3.mMediaPlayerState     // Catch: java.lang.Exception -> L49
            com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r0 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.COMPLETE     // Catch: java.lang.Exception -> L49
            if (r6 != r0) goto L45
            com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer$PlayerState r6 = com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.PlayerState.STARTED     // Catch: java.lang.Exception -> L49
            r3.mState = r6     // Catch: java.lang.Exception -> L49
        L45:
            r4.seekTo(r5)     // Catch: java.lang.Exception -> L49
            goto L4f
        L49:
            r4 = move-exception
            com.tencent.thumbplayer.log.TPBaseLogger r5 = r3.mLogger
            r5.printException(r4)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.seekToComm(android.media.MediaPlayer, int, int):void");
    }

    private void selectAudioTrack(int i16, long j16) {
        ResetActionInfo resetActionInfo = new ResetActionInfo();
        resetActionInfo.opaque = j16;
        resetActionInfo.externalAudioTrackIndex = i16;
        resetActionInfo.mResetType = 2;
        resetActionInfo.url = this.mUrl;
        playerResetStart(resetActionInfo);
    }

    private void selectSubTrack(int i16, long j16) {
        this.mExtSub.reset();
        ExternalTrackInfo externalTrackInfo = this.mSubTrackInfo.get(i16);
        this.mExtSub.setDataSource(externalTrackInfo.url, externalTrackInfo.httpHeader, j16);
        this.mExtSub.prepare();
    }

    private void setAudioAttributes(TPAudioAttributes tPAudioAttributes) throws IllegalArgumentException {
        if (tPAudioAttributes == null) {
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        this.mMediaPlayer.setAudioAttributes(this.mAttributes.toAndroidMediaAudioAttributes());
        this.mLogger.info("set audio attributes into MediaPlayer, API:" + i16 + ">=21, " + this.mAttributes.toString());
    }

    private void setInitParamsBeforePrepare() throws IllegalArgumentException {
        setAudioAttributes(this.mAttributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCheckBufferTimeOutByInfo() {
        synchronized (this.mCheckBufferTimerOutByInfoLock) {
            if (this.mCheckBufferTimeOutBySystemInfoTimer == null) {
                this.mCheckBufferTimeOutBySystemInfoTimer = TPThreadPool.getInstance().obtainScheduledExecutorService().schedule(new Runnable() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.7
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException {
                        if (TPSystemMediaPlayer.this.mState == PlayerState.PAUSED || !TPSystemMediaPlayer.this.mIsBuffering) {
                            return;
                        }
                        TPSystemMediaPlayer.this.mLogger.error("startCheckBufferTimeOutByInfo, buffer last too long");
                        TPSystemMediaPlayer.this.mState = PlayerState.ERROR;
                        TPSystemMediaPlayer.this.mediaPlayerStopAndRelease();
                        TPSystemMediaPlayer.this.mIsBuffering = false;
                        TPSystemMediaPlayer.this.destroyCheckBufferTimeOutByInfo();
                        ITPPlayerBaseListener.IOnErrorListener iOnErrorListener = TPSystemMediaPlayer.this.mOnErrorListener;
                        if (iOnErrorListener != null) {
                            iOnErrorListener.onError(2001, TPSystemMediaPlayer.formatErrorCode(-110), 0L, 0L);
                        }
                    }
                }, this.mCheckBufferTimeroutFrequent * 400, TimeUnit.MILLISECONDS);
            }
        }
    }

    private void startCheckBufferingTimer() {
        synchronized (this.mCheckBuffingTimerLock) {
            if (!isAllowCheckBufferByPosition()) {
                this.mLogger.info("startCheckBufferingTimer, forbidden check buffer by position");
                return;
            }
            if (this.mBufferCheck == null) {
                final BufferCheck bufferCheck = new BufferCheck();
                this.mBufferCheck = bufferCheck;
                bufferCheck.mCheckAbort = false;
                bufferCheck.mCheckBuffingTimer = TPThreadPool.getInstance().obtainScheduledExecutorService().schedule(new Runnable() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.6
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException, InterruptedException {
                        while (!bufferCheck.mCheckAbort) {
                            TPSystemMediaPlayer.this.checkBuffingEvent();
                            try {
                                Thread.sleep(400L);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }, 0L, TimeUnit.MILLISECONDS);
            }
        }
    }

    private void startCheckPrepareTimeoutTimer() {
        this.mLogger.info("startCheckPrepareTimeoutTimer");
        synchronized (this.mCheckPrepareTimeoutLock) {
            if (this.mCheckPrepareTimeoutTask == null) {
                this.mCheckPrepareTimeoutTask = TPThreadPool.getInstance().obtainScheduledExecutorService().schedule(new Runnable() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPSystemMediaPlayer.5
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException {
                        if (TPSystemMediaPlayer.this.mState == PlayerState.PREPARING) {
                            TPSystemMediaPlayer.this.mLogger.error("startCheckPrepareTimeoutTimer, post error");
                            TPSystemMediaPlayer.this.mState = PlayerState.ERROR;
                            TPSystemMediaPlayer.this.mediaPlayerStopAndRelease();
                            TPSystemMediaPlayer.this.destroyCheckPrepareTimeoutTimer();
                            ITPPlayerBaseListener.IOnErrorListener iOnErrorListener = TPSystemMediaPlayer.this.mOnErrorListener;
                            if (iOnErrorListener != null) {
                                iOnErrorListener.onError(2001, TPSystemMediaPlayer.formatErrorCode(-110), 0L, 0L);
                            }
                        }
                    }
                }, this.mIntervalCheckPreparingTimeOut, TimeUnit.MILLISECONDS);
            }
        }
    }

    private int systemTrackType2TPTrackType(int i16) {
        if (2 == i16) {
            return 2;
        }
        if (1 == i16) {
            return 1;
        }
        return 4 == i16 ? 3 : 0;
    }

    private void unRegisterListener() {
        this.mMediaPlayer.setOnPreparedListener(null);
        this.mMediaPlayer.setOnCompletionListener(null);
        this.mMediaPlayer.setOnErrorListener(null);
        this.mMediaPlayer.setOnInfoListener(null);
        this.mMediaPlayer.setOnBufferingUpdateListener(null);
        this.mMediaPlayer.setOnSeekCompleteListener(null);
        this.mMediaPlayer.setOnVideoSizeChangedListener(null);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, String str2, List<TPOptionalParam> list) {
        addAudioTrackSource(str, null, str2, list);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, String str2, String str3) {
        addSubtitleSource(str, null, str2, str3);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void captureVideo(TPCaptureParams tPCaptureParams, TPCaptureCallBack tPCaptureCallBack) {
        if (this.mTpSystemCapture == null) {
            tPCaptureCallBack.onCaptureVideoFailed(TPGeneralError.UNMATCHED_STATE);
            return;
        }
        TPImageGeneratorParams tPImageGeneratorParams = new TPImageGeneratorParams();
        tPImageGeneratorParams.width = tPCaptureParams.width;
        tPImageGeneratorParams.height = tPCaptureParams.height;
        tPImageGeneratorParams.format = tPCaptureParams.format;
        tPImageGeneratorParams.requestedTimeMsToleranceBefore = tPCaptureParams.requestedTimeMsToleranceBefore;
        tPImageGeneratorParams.requestedTimeMsToleranceAfter = tPCaptureParams.requestedTimeMsToleranceAfter;
        this.mTpSystemCapture.generateImageAsyncAtTime(getCurrentPositionMs(), tPImageGeneratorParams, tPCaptureCallBack);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void deselectTrack(int i16, long j16) throws IllegalStateException {
        this.mLogger.info("deselectTrack, trackID " + i16);
        int size = this.mAudioTrackInfo.size();
        int size2 = this.mSubTrackInfo.size();
        if (i16 < size || i16 >= size2 + size) {
            this.mMediaPlayer.deselectTrack(i16);
            return;
        }
        int i17 = i16 - size;
        try {
            deselectSubTrack(i17, j16);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
        this.mSubTrackInfo.get(i17).info.isSelected = false;
        this.mCurSubTrackIndex = -1;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getAutoExpendBufferCount() {
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxReadDurationPosMs() {
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxReadFileOffset() {
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxWriteDurationPosMs() {
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxWriteFileOffset() {
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferedDurationMs() {
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferedSize() {
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getCurrentPositionMs() {
        if (this.mIsLive) {
            return 0L;
        }
        if (!this.mSuspend && this.mState != PlayerState.ERROR) {
            return (this.mState == PlayerState.IDLE || this.mState == PlayerState.INITIALIZED || this.mState == PlayerState.PREPARING || this.mState == PlayerState.STOPPED || this.mState == PlayerState.PREPARED) ? this.mStartPositionMs : this.mMediaPlayer.getCurrentPosition();
        }
        long j16 = this.mLastCheckPos;
        return j16 == -1 ? this.mStartPositionMs : j16;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDemuxerOffsetInFile() {
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDurationMs() {
        if (this.mIsLive) {
            return 0L;
        }
        if (this.mSuspend) {
            return this.mBaseDuration;
        }
        if (this.mState != PlayerState.PREPARED && this.mState != PlayerState.STARTED && this.mState != PlayerState.PAUSED) {
            return -1L;
        }
        if (this.mBaseDuration <= 0) {
            this.mBaseDuration = this.mMediaPlayer.getDuration();
        }
        long j16 = this.mCgiDuration;
        if (j16 > 0) {
            long j17 = this.mBaseDuration;
            if (j17 <= 0) {
                this.mBaseDuration = j16;
            } else {
                long jAbs = Math.abs(j16 - j17) * 100;
                long j18 = this.mCgiDuration;
                if (jAbs / j18 > 1) {
                    this.mBaseDuration = j18;
                }
            }
        }
        return this.mBaseDuration;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPDynamicStatisticParams getDynamicStatisticParams(boolean z16) {
        return null;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPGeneralPlayFlowParams getGeneralPlayFlowParams() {
        return null;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPlayableDurationMs() {
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPProgramInfo[] getProgramInfo() {
        return new TPProgramInfo[0];
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPropertyLong(int i16) {
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public String getPropertyString(int i16) {
        return null;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPTrackInfo[] getTrackInfo() throws IllegalStateException {
        MediaPlayer.TrackInfo[] trackInfo;
        if ((this.mState == PlayerState.PREPARED || this.mState == PlayerState.STARTED || this.mState == PlayerState.PAUSED) && TPSystemInfo.SDK_INT > 16) {
            try {
                trackInfo = this.mMediaPlayer.getTrackInfo();
            } catch (Exception unused) {
                this.mLogger.error("getTrackInfo, android getTrackInfo crash");
            }
        } else {
            trackInfo = null;
        }
        int i16 = 0;
        if (trackInfo == null && this.mAudioTrackInfo.isEmpty() && this.mSubTrackInfo.isEmpty()) {
            return new TPTrackInfo[0];
        }
        TPTrackInfo[] tPTrackInfoArr = new TPTrackInfo[this.mAudioTrackInfo.size() + this.mSubTrackInfo.size() + (trackInfo == null ? 0 : trackInfo.length)];
        Iterator<ExternalTrackInfo> it = this.mAudioTrackInfo.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            tPTrackInfoArr[i17] = it.next().info;
            i17++;
        }
        Iterator<ExternalTrackInfo> it5 = this.mSubTrackInfo.iterator();
        while (it5.hasNext()) {
            tPTrackInfoArr[i17] = it5.next().info;
            i17++;
        }
        if (trackInfo != null && trackInfo.length > 0) {
            int length = trackInfo.length;
            while (i16 < length) {
                MediaPlayer.TrackInfo trackInfo2 = trackInfo[i16];
                TPTrackInfo tPTrackInfo = new TPTrackInfo();
                tPTrackInfo.name = trackInfo2.getLanguage();
                tPTrackInfo.trackType = systemTrackType2TPTrackType(trackInfo2.getTrackType());
                this.mLogger.info("getTrackInfo index:" + i17 + ", type:" + tPTrackInfo.trackType + ", isselcted:" + tPTrackInfo.isSelected + ", name:" + tPTrackInfo.name);
                tPTrackInfoArr[i17] = tPTrackInfo;
                i16++;
                i17++;
            }
        }
        return tPTrackInfoArr;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoHeight() {
        this.mLogger.info("getVideoHeight, height:" + this.mVideoHeight);
        return this.mVideoHeight;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoWidth() {
        this.mLogger.info("getVideoWidth, width:" + this.mVideoWidth);
        return this.mVideoWidth;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public synchronized void pause() {
        this.mLogger.info("pause ");
        if (this.mSuspend) {
            ResetActionInfo resetActionInfo = this.mLastestAction;
            if (resetActionInfo != null) {
                resetActionInfo.state = PlayerState.PAUSED;
            }
            this.mLogger.warn("system player is busy.");
            return;
        }
        ITPSysPlayerExternalSubtitle iTPSysPlayerExternalSubtitle = this.mExtSub;
        if (iTPSysPlayerExternalSubtitle != null) {
            iTPSysPlayerExternalSubtitle.pauseAsync();
        }
        this.mMediaPlayer.pause();
        PlayerState playerState = PlayerState.PAUSED;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepare() throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.mMediaPlayerState == PlayerState.COMPLETE) {
            this.mLogger.warn("call prepare() on mMediaPlayerState==COMPLETE");
            return;
        }
        setInitParamsBeforePrepare();
        this.mLogger.info("prepare ");
        PlayerState playerState = PlayerState.PREPARING;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
        this.mMediaPlayer.prepare();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepareAsync() throws IllegalStateException, IllegalArgumentException {
        setInitParamsBeforePrepare();
        this.mLogger.info("prepareAsync ");
        PlayerState playerState = PlayerState.PREPARING;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
        this.mMediaPlayer.prepareAsync();
        startCheckPrepareTimeoutTimer();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public synchronized void release() {
        this.mLogger.info("release ");
        this.mExtSub.release();
        destroyCheckPrepareTimeoutTimer();
        destroyCheckBuffingTimer();
        destroyCheckBufferTimeOutByInfo();
        this.mState = PlayerState.RELEASE;
        mediaPlayerStopAndRelease();
        this.mOnPreparedListener = null;
        this.mOnCompletionListener = null;
        this.mOnInfoListener = null;
        this.mOnErrorListener = null;
        this.mOnSeekCompleteListener = null;
        this.mOnVideoSizeChangedListener = null;
        this.mOnSubtitleDataListener = null;
        this.mSurfaceObj = null;
        this.mLogger.info("release over.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public synchronized void reset() {
        this.mLogger.info("reset ");
        PlayerState playerState = PlayerState.IDLE;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
        this.mExtSub.reset();
        this.mMediaPlayer.reset();
        this.mStartPositionMs = 0;
        this.mSkipEndPositionMs = -1L;
        this.mIsLive = false;
        this.mCgiDuration = -1L;
        this.mCgiVideoHeight = -1;
        this.mCgiVideoWidth = -1;
        this.mAttributes = null;
        destroyCheckPrepareTimeoutTimer();
        destroyCheckBuffingTimer();
        destroyCheckBufferTimeOutByInfo();
        this.mLogger.info("reset over.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16) throws IllegalStateException {
        this.mLogger.info("seekTo, position: " + i16);
        if (this.mIsNotSeekable) {
            this.mLogger.info("current media is not seekable, ignore");
            return;
        }
        if (!this.mSuspend) {
            if (this.mMediaPlayerState == PlayerState.COMPLETE) {
                this.mState = PlayerState.STARTED;
            }
            this.mMediaPlayer.seekTo(i16);
        } else {
            ResetActionInfo resetActionInfo = this.mLastestAction;
            if (resetActionInfo != null) {
                resetActionInfo.position = i16;
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectProgram(int i16, long j16) {
        this.mLogger.error("selectProgram, android mediaplayer not support");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectTrack(int i16, long j16) throws IllegalStateException {
        MediaPlayer.TrackInfo[] trackInfo;
        this.mLogger.info("selectTrack, trackID:" + i16 + ", opaque:" + j16);
        int size = this.mAudioTrackInfo.size();
        int size2 = this.mSubTrackInfo.size();
        this.mAudioTrackInfo.size();
        ITPPlayerBaseListener.IOnInfoListener iOnInfoListener = this.mOnInfoListener;
        if (i16 >= 0 && i16 < size) {
            try {
                selectAudioTrack(i16, j16);
                this.mAudioTrackInfo.get(this.mCurAudioTrackIndex).info.isSelected = false;
                this.mAudioTrackInfo.get(i16).info.isSelected = true;
                this.mCurAudioTrackIndex = i16;
                return;
            } catch (Exception e16) {
                this.mLogger.printException(e16);
                if (iOnInfoListener != null) {
                    iOnInfoListener.onInfo(4, 2000L, formatErrorCode(-10000), Long.valueOf(j16));
                    return;
                }
                return;
            }
        }
        if (i16 >= size && i16 < size + size2) {
            int i17 = i16 - size;
            try {
                selectSubTrack(i17, j16);
            } catch (Exception e17) {
                this.mLogger.printException(e17);
                if (iOnInfoListener != null) {
                    iOnInfoListener.onInfo(4, 2000L, formatErrorCode(-10000), Long.valueOf(j16));
                }
            }
            int i18 = this.mCurSubTrackIndex;
            if (i18 >= 0 && i18 < size2) {
                this.mSubTrackInfo.get(i18).info.isSelected = false;
            }
            this.mSubTrackInfo.get(i17).info.isSelected = true;
            this.mCurSubTrackIndex = i16;
            return;
        }
        int i19 = i16 - (size + size2);
        if (this.mState != PlayerState.PREPARED && this.mState != PlayerState.STARTED && this.mState != PlayerState.PAUSED) {
            this.mLogger.error("selectTrack, illegal state:" + this.mState);
            return;
        }
        try {
            trackInfo = this.mMediaPlayer.getTrackInfo();
        } catch (Exception unused) {
            this.mLogger.error("getTrackInfo, android getTrackInfo crash");
            trackInfo = null;
        }
        if (trackInfo == null || trackInfo.length <= i19) {
            if (iOnInfoListener != null) {
                iOnInfoListener.onInfo(4, 2000L, formatErrorCode(TP_SYSTEM_PLAYER_INNER_TRACK_INDEX_ERR), Long.valueOf(j16));
                return;
            }
            return;
        }
        MediaPlayer.TrackInfo trackInfo2 = trackInfo[i19];
        if (trackInfo2.getTrackType() == 2) {
            this.mCurInnerAudioTrackIndex = i19;
        } else {
            if (trackInfo2.getTrackType() != 4) {
                if (iOnInfoListener != null) {
                    iOnInfoListener.onInfo(4, 2000L, formatErrorCode(TP_SYSTEM_PLAYER_INNER_TRACK_TYPE_NOT_SUPPORT), Long.valueOf(j16));
                    return;
                }
                return;
            }
            this.mSelectSubtitleIndex = i19;
        }
        this.mMediaPlayer.selectTrack(i19);
        if (iOnInfoListener != null) {
            iOnInfoListener.onInfo(4, 1000L, 0L, Long.valueOf(j16));
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioGainRatio(float f16) {
        this.mLogger.info("setAudioGainRatio, : " + f16);
        this.mAudioGain = f16;
        try {
            if (this.mMediaPlayer != null) {
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                float f17 = this.mAudioGain;
                mediaPlayer.setVolume(f17, f17);
            }
        } catch (IllegalStateException e16) {
            this.mLogger.info("setAudioGainRatio ex : " + e16.toString());
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioNormalizeVolumeParams(String str) {
        this.mLogger.info("setAudioNormalizeVolumeParams not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mLogger.info("setDataSource\uff0c url: " + str);
        this.mUrl = str;
        this.mMediaPlayer.setDataSource(str);
        this.mTpSystemCapture = new TPSystemCapture(str);
        PlayerState playerState = PlayerState.INITIALIZED;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16) {
        this.mLogger.info("setLoopback, : " + z16);
        this.mIsLoopback = z16;
        this.mMediaPlayer.setLooping(z16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnAudioPcmOutputListener(ITPPlayerBaseListener.IOnAudioPcmOutListener iOnAudioPcmOutListener) {
        throw new IllegalStateException("system Mediaplayer cannot support audio frame out");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnAudioProcessOutputListener(ITPPlayerBaseListener.IOnAudioProcessOutListener iOnAudioProcessOutListener) {
        throw new IllegalStateException("system Mediaplayer cannot support audio postprocess frame out");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnCompletionListener(ITPPlayerBaseListener.IOnCompletionListener iOnCompletionListener) {
        this.mOnCompletionListener = iOnCompletionListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDemuxerListener(ITPPlayerBaseListener.IOnDemuxerListener iOnDemuxerListener) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDetailInfoListener(ITPPlayerBaseListener.IOnDetailInfoListener iOnDetailInfoListener) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnErrorListener(ITPPlayerBaseListener.IOnErrorListener iOnErrorListener) {
        this.mOnErrorListener = iOnErrorListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnEventRecordListener(ITPPlayerBaseListener.IOnEventRecordListener iOnEventRecordListener) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnInfoListener(ITPPlayerBaseListener.IOnInfoListener iOnInfoListener) {
        this.mOnInfoListener = iOnInfoListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnPreparedListener(ITPPlayerBaseListener.IOnPreparedListener iOnPreparedListener) {
        this.mOnPreparedListener = iOnPreparedListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSeekCompleteListener(ITPPlayerBaseListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        this.mOnSeekCompleteListener = iOnSeekCompleteListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSubtitleDataListener(ITPPlayerBaseListener.IOnSubtitleDataListener iOnSubtitleDataListener) {
        this.mOnSubtitleDataListener = iOnSubtitleDataListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSubtitleFrameOutListener(ITPPlayerBaseListener.IOnSubtitleFrameOutListener iOnSubtitleFrameOutListener) {
        this.mOnSubtitleFrameOutListener = iOnSubtitleFrameOutListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoFrameOutListener(ITPPlayerBaseListener.IOnVideoFrameOutListener iOnVideoFrameOutListener) {
        throw new IllegalStateException("system Mediaplayer cannot support video frame out");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoProcessOutputListener(ITPPlayerBaseListener.IOnVideoProcessOutListener iOnVideoProcessOutListener) {
        throw new IllegalStateException("system Mediaplayer cannot support video postprocess frame out");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoSizeChangedListener(ITPPlayerBaseListener.IOnVideoSizeChangedListener iOnVideoSizeChangedListener) {
        this.mOnVideoSizeChangedListener = iOnVideoSizeChangedListener;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOutputMute(boolean z16) {
        this.mLogger.info("setOutputMute, : " + z16);
        this.mMute = z16;
        try {
            if (z16) {
                this.mMediaPlayer.setVolume(0.0f, 0.0f);
                this.mLogger.info("setOutputMute, true");
            } else {
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                float f16 = this.mAudioGain;
                mediaPlayer.setVolume(f16, f16);
                this.mLogger.info("setOutputMute, false, mAudioGain: " + this.mAudioGain);
            }
        } catch (Exception e16) {
            this.mLogger.info("setOutputMute, Exception: " + e16.toString());
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySharpenSwitch() {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySpeedRatio(float f16) {
        this.mLogger.info("setPlaySpeedRatio, : " + f16);
        this.mPlaySpeed = f16;
        this.mLogger.info("setPlaySpeedRatio play speed:" + f16);
        try {
            PlaybackParams playbackParams = this.mMediaPlayer.getPlaybackParams();
            if (playbackParams.getSpeed() != f16) {
                playbackParams.setSpeed(f16);
                this.mMediaPlayer.setPlaybackParams(playbackParams);
            }
        } catch (Exception e16) {
            this.mLogger.printException(e16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        int key = tPOptionalParam.getKey();
        if (key == 1) {
            this.mCgiDuration = tPOptionalParam.getParamLong().value;
            return;
        }
        if (key == 2) {
            this.mCgiVideoWidth = (int) tPOptionalParam.getParamLong().value;
            this.mLogger.info("setPlayerOptionalParam, video width:" + this.mCgiVideoWidth);
            return;
        }
        if (key == 3) {
            this.mCgiVideoHeight = (int) tPOptionalParam.getParamLong().value;
            this.mLogger.info("setPlayerOptionalParam, video height:" + this.mCgiVideoHeight);
            return;
        }
        if (key == 4) {
            this.mIsLive = tPOptionalParam.getParamBoolean().value;
            this.mIsNotSeekable = true;
            this.mLogger.info("setPlayerOptionalParam, is live:" + this.mIsLive);
            return;
        }
        if (key == 5) {
            this.mIsAllowCheckBuffingByPosition = tPOptionalParam.getParamBoolean().value;
            return;
        }
        if (key == 7) {
            this.mCheckBufferFrequent = (int) (tPOptionalParam.getParamLong().value / 400);
            this.mLogger.info("setPlayerOptionalParam, on buffer timeout:" + tPOptionalParam.getParamLong().value + "(ms)");
            return;
        }
        if (key == 100) {
            this.mStartPositionMs = (int) tPOptionalParam.getParamLong().value;
            this.mLogger.info("setPlayerOptionalParam, start position:" + this.mStartPositionMs);
            return;
        }
        if (key == 107) {
            this.mCheckBufferTimeroutFrequent = (int) ((tPOptionalParam.getParamLong().value + 400) / 400);
            this.mLogger.info("setPlayerOptionalParam, buffer timeout:" + tPOptionalParam.getParamLong().value + "(ms)");
            return;
        }
        if (key == 128) {
            this.mIntervalCheckPreparingTimeOut = tPOptionalParam.getParamLong().value;
            this.mLogger.info("setPlayerOptionalParam, prepare timeout:" + this.mIntervalCheckPreparingTimeOut + "(ms)");
            return;
        }
        if (key == 414) {
            this.mAttributes = (TPAudioAttributes) tPOptionalParam.getParamObject().objectValue;
            this.mLogger.info("setPlayerOptionalParam, " + this.mAttributes.toString());
            return;
        }
        if (key == 450) {
            int i16 = (int) tPOptionalParam.getParamLong().value;
            ITPSysPlayerExternalSubtitle iTPSysPlayerExternalSubtitle = this.mExtSub;
            if (iTPSysPlayerExternalSubtitle != null) {
                iTPSysPlayerExternalSubtitle.setSubtitleType(i16);
            }
            TPLogUtil.i(TAG, "setPlayerOptionalParam, subtitle type:" + tPOptionalParam.getParamLong().value);
            return;
        }
        if (key == 500) {
            this.mSkipEndPositionMs = tPOptionalParam.getParamLong().value;
            this.mLogger.info("setPlayerOptionalParam, skip end position:" + this.mSkipEndPositionMs);
            return;
        }
        if (key != 507) {
            return;
        }
        TPSubtitleRenderModel tPSubtitleRenderModel = (TPSubtitleRenderModel) tPOptionalParam.getParamObject().objectValue;
        ITPSysPlayerExternalSubtitle iTPSysPlayerExternalSubtitle2 = this.mExtSub;
        if (iTPSysPlayerExternalSubtitle2 != null) {
            iTPSysPlayerExternalSubtitle2.setSubtitleRenderModel(tPSubtitleRenderModel);
        }
        TPLogUtil.i(TAG, "setPlayerOptionalParam, subtitle render model");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setSurface(Surface surface, @TPCommonEnum.TPSurfaceType int i16) {
        this.mLogger.info("setSurface, surface: " + surface);
        this.mSurfaceObj = surface;
        this.mMediaPlayer.setSurface(surface);
        this.mLogger.info("setSurface over, surface: " + surface);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.mLogger.info("setSurfaceHolder, sh: " + surfaceHolder);
        this.mSurfaceObj = surfaceHolder;
        this.mMediaPlayer.setDisplay(surfaceHolder);
        this.mLogger.info("setSurfaceHolder over, sh: " + surfaceHolder);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void start() throws IllegalStateException {
        this.mLogger.info("start ");
        if (this.mSuspend) {
            ResetActionInfo resetActionInfo = this.mLastestAction;
            if (resetActionInfo != null) {
                resetActionInfo.state = PlayerState.STARTED;
            }
            this.mLogger.warn("system player is busy.");
            return;
        }
        if (this.mState != PlayerState.PREPARED && this.mState != PlayerState.PAUSED) {
            this.mLogger.warn("start(), illegal state, state:" + this.mState);
            return;
        }
        ITPSysPlayerExternalSubtitle iTPSysPlayerExternalSubtitle = this.mExtSub;
        if (iTPSysPlayerExternalSubtitle != null) {
            iTPSysPlayerExternalSubtitle.startAsync();
        }
        this.mMediaPlayer.start();
        PlayerState playerState = PlayerState.STARTED;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
        float f16 = this.mPlaySpeed;
        if (f16 != 1.0d) {
            setPlaySpeedRatio(f16);
        }
        startCheckBufferingTimer();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public synchronized void stop() {
        this.mLogger.info("stop ");
        destroyCheckPrepareTimeoutTimer();
        destroyCheckBuffingTimer();
        destroyCheckBufferTimeOutByInfo();
        this.mState = PlayerState.STOPPED;
        mediaPlayerstop();
        this.mCurAudioTrackIndex = 0;
        this.mCurSubTrackIndex = -1;
        this.mLastestAction = null;
        this.mSelectSubtitleIndex = -1;
        this.mCurInnerAudioTrackIndex = -1;
        this.mExtSub.stop();
        this.mPosChangeCount = 0L;
        this.mLogger.info("stop over.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(ITPMediaAsset iTPMediaAsset, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchHdrModeWithSurface(Surface surface, int i16, int i17) {
        this.mSurfaceObj = surface;
        this.mMediaPlayer.setSurface(surface);
        this.mLogger.info("setSurface over, surface: " + surface);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void updateLoggerContext(TPLoggerContext tPLoggerContext) {
        this.mLogger.updateContext(new TPLoggerContext(tPLoggerContext, TAG));
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, Map<String, String> map, String str2, List<TPOptionalParam> list) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.mLogger.error("addAudioTrackSource, illegal argument.");
            return;
        }
        TPTrackInfo tPTrackInfo = new TPTrackInfo();
        tPTrackInfo.name = str2;
        tPTrackInfo.isExclusive = true;
        tPTrackInfo.isInternal = false;
        tPTrackInfo.isSelected = false;
        tPTrackInfo.trackType = 2;
        ExternalTrackInfo externalTrackInfo = new ExternalTrackInfo();
        externalTrackInfo.info = tPTrackInfo;
        externalTrackInfo.url = str;
        externalTrackInfo.httpHeader = map;
        externalTrackInfo.paramData = list;
        this.mLogger.info("addAudioTrackSource, name:" + tPTrackInfo.name + ", url:" + str2);
        this.mAudioTrackInfo.add(externalTrackInfo);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, Map<String, String> map, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            this.mLogger.error("addSubtitleSource, illegal argument.");
            return;
        }
        TPTrackInfo tPTrackInfo = new TPTrackInfo();
        tPTrackInfo.name = str3;
        tPTrackInfo.isExclusive = true;
        tPTrackInfo.isInternal = false;
        tPTrackInfo.isSelected = false;
        tPTrackInfo.trackType = 3;
        ExternalTrackInfo externalTrackInfo = new ExternalTrackInfo();
        externalTrackInfo.info = tPTrackInfo;
        externalTrackInfo.url = str;
        externalTrackInfo.httpHeader = map;
        this.mLogger.info("addSubtitleSource, name:" + tPTrackInfo.name + ", url:" + str3);
        this.mSubTrackInfo.add(externalTrackInfo);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        this.mLogger.info("switchDefinition, defUrl: " + str);
        if (TextUtils.isEmpty(str)) {
            this.mLogger.info("switchDefinition, defUrl is null");
            return;
        }
        this.mUrl = str;
        ResetActionInfo resetActionInfo = new ResetActionInfo();
        resetActionInfo.opaque = j16;
        resetActionInfo.externalAudioTrackIndex = this.mCurAudioTrackIndex;
        resetActionInfo.mResetType = 1;
        resetActionInfo.url = str;
        try {
            playerResetStart(resetActionInfo);
        } catch (Exception unused) {
            throw new IllegalStateException("playerResetStart");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16, long j16, long j17) {
        this.mLogger.info("setLoopback, : " + z16 + ", loopStart: " + j16 + ", loopEnd: " + j17);
        if (j16 >= 0) {
            long j18 = this.mBaseDuration;
            if (j16 <= j18 && j17 <= j18) {
                this.mIsLoopback = z16;
                this.mLoopStartPositionMs = j16;
                this.mLoopEndPositionMs = j17;
                this.mMediaPlayer.setLooping(z16);
                return;
            }
        }
        throw new IllegalArgumentException("position error, must more than 0 and less than duration");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mLogger.info("setDataSource httpHeader, url: " + str);
        this.mUrl = str;
        this.mHeader = map;
        this.mMediaPlayer.setDataSource(this.mContext, Uri.parse(str), this.mHeader);
        this.mTpSystemCapture = new TPSystemCapture(str);
        PlayerState playerState = PlayerState.INITIALIZED;
        this.mState = playerState;
        this.mMediaPlayerState = playerState;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16, @TPCommonEnum.TPSeekMode int i17) throws IllegalStateException {
        this.mLogger.info("seekTo, position: " + i16 + ", mode: " + i17);
        if (this.mIsNotSeekable) {
            this.mLogger.info("current media is not seekable, ignore");
            return;
        }
        if (this.mSuspend) {
            ResetActionInfo resetActionInfo = this.mLastestAction;
            if (resetActionInfo != null) {
                resetActionInfo.position = i16;
                return;
            }
            return;
        }
        seekToComm(this.mMediaPlayer, i16, i17);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, Map<String, String> map, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        this.mLogger.info("switchDefinition, defUrl: " + str);
        if (TextUtils.isEmpty(str)) {
            this.mLogger.info("switchDefinition, defUrl is null");
            return;
        }
        this.mUrl = str;
        ResetActionInfo resetActionInfo = new ResetActionInfo();
        resetActionInfo.opaque = j16;
        resetActionInfo.externalAudioTrackIndex = this.mCurAudioTrackIndex;
        resetActionInfo.mResetType = 1;
        resetActionInfo.url = str;
        try {
            playerResetStart(resetActionInfo);
        } catch (Exception unused) {
            throw new IllegalStateException("playerResetStart");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ParcelFileDescriptor parcelFileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        if (parcelFileDescriptor != null) {
            this.mLogger.info("setDataSource pfd\uff0c pfd: " + parcelFileDescriptor.toString());
            this.mFd = parcelFileDescriptor.getFileDescriptor();
            this.mMediaPlayer.setDataSource(parcelFileDescriptor.getFileDescriptor());
            this.mTpSystemCapture = new TPSystemCapture(parcelFileDescriptor.getFileDescriptor());
            PlayerState playerState = PlayerState.INITIALIZED;
            this.mState = playerState;
            this.mMediaPlayerState = playerState;
            return;
        }
        this.mLogger.info("setDataSource pfd is null ");
        throw new IllegalArgumentException("pfd is null");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        if (assetFileDescriptor != null) {
            this.mLogger.info("setDataSource afd\uff0c afd: " + assetFileDescriptor.toString());
            this.mAssetFd = assetFileDescriptor;
            handleSetDataSourceWithAfd(assetFileDescriptor);
            this.mTpSystemCapture = new TPSystemCapture(assetFileDescriptor);
            PlayerState playerState = PlayerState.INITIALIZED;
            this.mState = playerState;
            this.mMediaPlayerState = playerState;
            return;
        }
        this.mLogger.info("setDataSource afd is null ");
        throw new IllegalArgumentException("afd is null");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ITPMediaAsset iTPMediaAsset) {
        throw new IllegalArgumentException("setDataSource by asset, android mediaplayer not support");
    }
}
