package com.tencent.thumbplayer.adapter;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.thumbplayer.adapter.TPPlaybackParams;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBase;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener;
import com.tencent.thumbplayer.adapter.player.TPPlayerBaseFactory;
import com.tencent.thumbplayer.adapter.player.TPUrlDataSource;
import com.tencent.thumbplayer.adapter.strategy.ITPStrategy;
import com.tencent.thumbplayer.adapter.strategy.TPStrategyFactory;
import com.tencent.thumbplayer.adapter.strategy.model.TPStrategyConfig;
import com.tencent.thumbplayer.adapter.strategy.model.TPStrategyContext;
import com.tencent.thumbplayer.api.TPAudioFrameBuffer;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.api.TPCaptureParams;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPDrmInfo;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerDetailInfo;
import com.tencent.thumbplayer.api.TPPlayerState;
import com.tencent.thumbplayer.api.TPPostProcessFrameBuffer;
import com.tencent.thumbplayer.api.TPProgramInfo;
import com.tencent.thumbplayer.api.TPRemoteSdpInfo;
import com.tencent.thumbplayer.api.TPSubtitleData;
import com.tencent.thumbplayer.api.TPSubtitleFrameBuffer;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.TPVideoFrameBuffer;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer;
import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;
import com.tencent.thumbplayer.log.TPBaseLogger;
import com.tencent.thumbplayer.log.TPLoggerContext;
import com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPPlayerAdapter implements ITPPlayerAdapter, ITPPlayerBaseListener.IOnStateChangeListener {
    private static final int PLAYER_REOPEN_TYPE_ERROR_RETRY = 1;
    private static final int PLAYER_REOPEN_TYPE_UNKNOWN = 0;
    private static final int PLAYER_REOPEN_TYPE_USER_FORCE_REOPEN = 2;
    private static final String TAG = "TPPlayerAdapter";
    private Context mContext;
    private boolean mIsReopening;
    private TPBaseLogger mLogger;
    private ITPPlayerBase mPlayerBase;
    private TPPlayerBaseCallback mPlayerCallback;
    private TPPlaybackParams mPlayerInitParams;
    private TPPlayerBaseListeners mPlayerListeners;
    private TPPlayerState mPlayerState;
    private int mPlayerType;
    private ITPInnerRichMediaSynchronizer mRichMediaProcessor;
    private TPPlayerStateStrategy mStateChecker;
    private TPLoggerContext mTPLoggerContext;
    private TPPlaybackInfo mTPPlaybackInfo;
    private ITPStrategy mTpStrategy;
    private int mReopenType = 0;
    private int apiCallGetCurrentPositionMs = 0;

    /* renamed from: com.tencent.thumbplayer.adapter.TPPlayerAdapter$1 */
    public class AnonymousClass1 implements ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener {
        public AnonymousClass1() {
        }

        @Override // com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener
        public long onGetCurrentPositionMs(ITPRichMediaSynchronizer iTPRichMediaSynchronizer) {
            return TPPlayerAdapter.this.getCurrentPositionMs();
        }
    }

    public class TPPlayerBaseCallback implements ITPPlayerBaseListener.IOnPreparedListener, ITPPlayerBaseListener.IOnCompletionListener, ITPPlayerBaseListener.IOnInfoListener, ITPPlayerBaseListener.IOnErrorListener, ITPPlayerBaseListener.IOnSeekCompleteListener, ITPPlayerBaseListener.IOnVideoSizeChangedListener, ITPPlayerBaseListener.IOnSubtitleDataListener, ITPPlayerBaseListener.IOnSubtitleFrameOutListener, ITPPlayerBaseListener.IOnVideoFrameOutListener, ITPPlayerBaseListener.IOnAudioPcmOutListener, ITPPlayerBaseListener.IOnVideoProcessOutListener, ITPPlayerBaseListener.IOnAudioProcessOutListener, ITPPlayerBaseListener.IOnDetailInfoListener, ITPPlayerBaseListener.IOnEventRecordListener, ITPPlayerBaseListener.IOnDemuxerListener {
        private TPPlayerBaseCallback() {
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnAudioPcmOutListener
        public void onAudioPcmOut(TPAudioFrameBuffer tPAudioFrameBuffer) {
            TPPlayerAdapter.this.handleOnAudioFrameOut(tPAudioFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnAudioProcessOutListener
        public TPPostProcessFrameBuffer onAudioProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
            return TPPlayerAdapter.this.handleOnAudioProcessFrameOut(tPPostProcessFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnCompletionListener
        public void onCompletion() {
            TPPlayerAdapter.this.handleOnComplete();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnDetailInfoListener
        public void onDetailInfo(TPPlayerDetailInfo tPPlayerDetailInfo) {
            TPPlayerAdapter.this.handleOnDetailInfo(tPPlayerDetailInfo);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnEventRecordListener
        public void onDrmInfo(TPDrmInfo tPDrmInfo) {
            TPPlayerAdapter.this.handleOnDrmInfo(tPDrmInfo);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnErrorListener
        public void onError(int i16, int i17, long j16, long j17) {
            TPPlayerAdapter.this.handleOnError(i16, i17, j16, j17);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnInfoListener
        public void onInfo(int i16, long j16, long j17, Object obj) {
            TPPlayerAdapter.this.handleOnInfo(i16, j16, j17, obj);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnPreparedListener
        public void onPrepared() {
            TPPlayerAdapter.this.handleOnPrepared();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnDemuxerListener
        public TPRemoteSdpInfo onSdpExchange(String str, int i16) {
            return TPPlayerAdapter.this.handleOnSdpExchange(str, i16);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSeekCompleteListener
        public void onSeekComplete() {
            TPPlayerAdapter.this.handleOnSeekComplete();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSubtitleDataListener
        public void onSubtitleData(TPSubtitleData tPSubtitleData) {
            TPPlayerAdapter.this.handleOnSubtitleData(tPSubtitleData);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSubtitleFrameOutListener
        public void onSubtitleFrameOut(TPSubtitleFrameBuffer tPSubtitleFrameBuffer) {
            TPPlayerAdapter.this.handleOnSubtitleFrameOut(tPSubtitleFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoFrameOutListener
        public void onVideoFrameOut(TPVideoFrameBuffer tPVideoFrameBuffer) {
            TPPlayerAdapter.this.handleOnVideoFrameOut(tPVideoFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoProcessOutListener
        public TPPostProcessFrameBuffer onVideoProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
            return TPPlayerAdapter.this.handleOnVideoProcessFrameOut(tPPostProcessFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoSizeChangedListener
        public void onVideoSizeChanged(long j16, long j17) {
            TPPlayerAdapter.this.handleOnVideoSizeChange(j16, j17);
        }

        public /* synthetic */ TPPlayerBaseCallback(TPPlayerAdapter tPPlayerAdapter, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public TPPlayerAdapter(Context context, TPLoggerContext tPLoggerContext) {
        TPLoggerContext tPLoggerContext2 = new TPLoggerContext(tPLoggerContext, TAG);
        this.mTPLoggerContext = tPLoggerContext2;
        this.mLogger = new TPBaseLogger(tPLoggerContext2);
        this.mContext = context;
        TPPlayerState tPPlayerState = new TPPlayerState();
        this.mPlayerState = tPPlayerState;
        tPPlayerState.setOnPlayerStateChangeListener(this);
        this.mPlayerInitParams = new TPPlaybackParams();
        this.mPlayerCallback = new TPPlayerBaseCallback();
        this.mPlayerListeners = new TPPlayerBaseListeners(this.mTPLoggerContext.getTag());
        this.mStateChecker = new TPPlayerStateStrategy(this.mPlayerState);
        this.mTPPlaybackInfo = new TPPlaybackInfo();
    }

    private void backupVideoInfo() {
        if (isThumbPlayer()) {
            TPPlaybackInfo info = TPPlaybackInfo.parseInfo(getPropertyString(0));
            this.mTPPlaybackInfo = info;
            info.setVideoLevel((int) this.mPlayerBase.getPropertyLong(204));
            this.mTPPlaybackInfo.setVideoProfile((int) this.mPlayerBase.getPropertyLong(203));
            this.mTPPlaybackInfo.setAudioProfile((int) this.mPlayerBase.getPropertyLong(102));
            this.mTPPlaybackInfo.setVideoCodedId((int) this.mPlayerBase.getPropertyLong(201));
            this.mTPPlaybackInfo.setVideoColorSpace((int) this.mPlayerBase.getPropertyLong(210));
        }
        if (this.mTPPlaybackInfo == null) {
            this.mTPPlaybackInfo = new TPPlaybackInfo();
        }
        this.mTPPlaybackInfo.setDurationMs(this.mPlayerBase.getDurationMs());
        TPOptionalParam optionalParam = this.mPlayerInitParams.getOptionalParam(100);
        if (optionalParam != null) {
            this.mTPPlaybackInfo.setCurrentPositionMs(optionalParam.getParamLong().value);
        }
    }

    private ITPPlayerBase createPlayerBase(int i16, TPLoggerContext tPLoggerContext) {
        ITPPlayerBase iTPPlayerBaseCreateThumbPlayer;
        try {
        } catch (Exception e16) {
            this.mLogger.info("to create Player," + e16.toString());
        }
        if (i16 == 1) {
            this.mLogger.info("to create androidPlayer");
            iTPPlayerBaseCreateThumbPlayer = TPPlayerBaseFactory.createSystemMediaPlayer(this.mContext, this.mPlayerInitParams.supportClip(), tPLoggerContext);
        } else if (i16 == 2) {
            this.mLogger.info("to create thumbPlayer");
            iTPPlayerBaseCreateThumbPlayer = TPPlayerBaseFactory.createThumbPlayer(this.mContext, tPLoggerContext);
        } else if (i16 == 3) {
            this.mLogger.info("to create thumbPlayer software dec");
            iTPPlayerBaseCreateThumbPlayer = TPPlayerBaseFactory.createThumbPlayer(this.mContext, tPLoggerContext);
        } else {
            this.mLogger.info("to create no Player");
            iTPPlayerBaseCreateThumbPlayer = null;
        }
        if (iTPPlayerBaseCreateThumbPlayer == null) {
            this.mLogger.info("play is null!");
            return null;
        }
        this.mPlayerType = i16;
        setPlayerParamBeforePrepare(iTPPlayerBaseCreateThumbPlayer);
        return iTPPlayerBaseCreateThumbPlayer;
    }

    private ITPStrategy createPlayerStrategy(TPPlaybackParams tPPlaybackParams) {
        TPStrategyConfig tPStrategyConfig;
        try {
            tPStrategyConfig = new TPStrategyConfig(tPPlaybackParams);
        } catch (IllegalArgumentException unused) {
            tPStrategyConfig = new TPStrategyConfig(null);
        }
        return TPStrategyFactory.createStrategy(tPStrategyConfig);
    }

    public void handleOnAudioFrameOut(TPAudioFrameBuffer tPAudioFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onAudioPcmOut(tPAudioFrameBuffer);
        }
    }

    public TPPostProcessFrameBuffer handleOnAudioProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            return this.mPlayerListeners.onAudioProcessFrameOut(tPPostProcessFrameBuffer);
        }
        return null;
    }

    public void handleOnComplete() {
        if (!this.mStateChecker.validStateCallback(2)) {
            this.mLogger.info("handleOnComplete, invalid state");
        } else {
            this.mPlayerState.changeState(7);
            this.mPlayerListeners.onCompletion();
        }
    }

    public void handleOnDetailInfo(TPPlayerDetailInfo tPPlayerDetailInfo) {
        this.mPlayerListeners.onDetailInfo(tPPlayerDetailInfo);
    }

    public void handleOnDrmInfo(TPDrmInfo tPDrmInfo) {
        this.mPlayerListeners.onDrmInfo(tPDrmInfo);
    }

    public void handleOnError(int i16, int i17, long j16, long j17) {
        if (this.mStateChecker.validStateCallback(4)) {
            ITPStrategy iTPStrategy = this.mTpStrategy;
            TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
            int iStrategyForRetry = iTPStrategy.strategyForRetry(tPPlaybackInfo, new TPStrategyContext(this.mPlayerType, i16, i17, tPPlaybackInfo.getDefinition()));
            if (iStrategyForRetry == 0) {
                this.mPlayerState.changeState(10);
                this.mPlayerListeners.onError(i16, i17, j16, j17);
                return;
            }
            try {
                reopenPlayer(iStrategyForRetry, 1);
            } catch (IOException e16) {
                this.mLogger.printException(e16);
                this.mPlayerState.changeState(10);
                this.mPlayerListeners.onError(i16, i17, j16, j17);
            } catch (IllegalStateException e17) {
                this.mLogger.printException(e17);
                this.mPlayerState.changeState(10);
                this.mPlayerListeners.onError(i16, i17, j16, j17);
            }
        }
    }

    public void handleOnInfo(int i16, long j16, long j17, Object obj) {
        TPPlaybackInfo tPPlaybackInfo;
        if (this.mIsReopening) {
            this.mLogger.info("handleOnInfo, mIsReopening");
            return;
        }
        if (i16 == 152 && (tPPlaybackInfo = this.mTPPlaybackInfo) != null) {
            tPPlaybackInfo.setCurrentPlayClipNo(((int) j16) + 1);
        }
        this.mPlayerListeners.onInfo(i16, j16, j17, obj);
    }

    public void handleOnPrepared() {
        this.mPlayerListeners.onInfo(1000, this.mPlayerType, 0L, null);
        if (this.mIsReopening) {
            if (this.mPlayerState.innerPlayState() != 3) {
                this.mLogger.warn("handleOnPrepared, invalid state, mIsRetrying.");
                return;
            }
        } else if (!this.mStateChecker.validStateCallback(1)) {
            this.mLogger.info("handleOnPrepared, invalid state");
            return;
        }
        backupVideoInfo();
        setPlayerParamAfterPrepared(this.mPlayerBase);
        if (!this.mIsReopening) {
            this.mPlayerState.setInnerPlayStateState(4);
            this.mPlayerState.changeState(4);
            this.mPlayerListeners.onPrepared();
            return;
        }
        this.mIsReopening = false;
        this.mLogger.info("handleOnPrepared, mIsRetrying, recoverState, state:" + this.mPlayerState.state());
        int iState = this.mPlayerState.state();
        this.mPlayerState.changeState(4);
        if (this.mPlayerState.lastState() == 3) {
            this.mPlayerListeners.onPrepared();
        }
        if (this.mReopenType == 1) {
            this.mPlayerListeners.onInfo(1014, 0L, 0L, null);
        } else {
            this.mPlayerListeners.onInfo(201, 0L, 0L, null);
        }
        this.mReopenType = 0;
        recoverPlayer(iState);
    }

    public TPRemoteSdpInfo handleOnSdpExchange(String str, int i16) {
        return this.mPlayerListeners.onSdpExchange(str, i16);
    }

    public void handleOnSeekComplete() {
        if (this.mStateChecker.validStateCallback(5)) {
            this.mPlayerListeners.onSeekComplete();
        }
    }

    public void handleOnSubtitleData(TPSubtitleData tPSubtitleData) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onSubtitleData(tPSubtitleData);
        } else {
            this.mLogger.info("handleOnSubtitleData, invalid state");
        }
    }

    public void handleOnSubtitleFrameOut(TPSubtitleFrameBuffer tPSubtitleFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onSubtitleFrameOut(tPSubtitleFrameBuffer);
        } else {
            this.mLogger.info("handleOnSubtitleFrameOut, invalid state");
        }
    }

    public void handleOnVideoFrameOut(TPVideoFrameBuffer tPVideoFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onVideoFrameOut(tPVideoFrameBuffer);
        } else {
            this.mLogger.info("handleOnVideoFrameOut, invalid state");
        }
    }

    public TPPostProcessFrameBuffer handleOnVideoProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            return this.mPlayerListeners.onVideoProcessFrameOut(tPPostProcessFrameBuffer);
        }
        return null;
    }

    public void handleOnVideoSizeChange(long j16, long j17) {
        if (!this.mStateChecker.validStateCallback(6)) {
            this.mLogger.info("handleOnVideoSizeChange, invalid state");
            return;
        }
        this.mTPPlaybackInfo.setHeight(j17);
        this.mTPPlaybackInfo.setWidth(j16);
        this.mPlayerListeners.onVideoSizeChanged(j16, j17);
    }

    private boolean isThumbPlayer() {
        int i16 = this.mPlayerType;
        return i16 == 2 || i16 == 3;
    }

    private void recoverPlayer(int i16) {
        if (i16 != 5) {
            return;
        }
        try {
            this.mPlayerBase.start();
            this.mPlayerState.changeState(5);
        } catch (IllegalStateException e16) {
            this.mLogger.printException(e16);
        }
    }

    private int selectPlayer() {
        if (this.mTpStrategy == null) {
            this.mTpStrategy = createPlayerStrategy(this.mPlayerInitParams);
        }
        return this.mTpStrategy.strategyForOpen(this.mTPPlaybackInfo);
    }

    private void setPlayerParamAfterPrepared(ITPPlayerBase iTPPlayerBase) {
        TPProgramInfo selectProgramInfo;
        TPProgramInfo tPProgramInfo;
        TPProgramInfo[] programInfo = getProgramInfo();
        if (programInfo == null || (selectProgramInfo = this.mPlayerInitParams.getSelectProgramInfo()) == null) {
            return;
        }
        for (int i16 = 0; i16 < programInfo.length; i16++) {
            if (!TextUtils.isEmpty(selectProgramInfo.url) && (tPProgramInfo = programInfo[i16]) != null && selectProgramInfo.url.equals(tPProgramInfo.url)) {
                iTPPlayerBase.selectProgram(i16, -1L);
                return;
            }
        }
    }

    private void setPlayerParamBeforePrepare(ITPPlayerBase iTPPlayerBase) {
        iTPPlayerBase.setOnInfoListener(this.mPlayerCallback);
        iTPPlayerBase.setOnPreparedListener(this.mPlayerCallback);
        iTPPlayerBase.setOnCompletionListener(this.mPlayerCallback);
        iTPPlayerBase.setOnErrorListener(this.mPlayerCallback);
        iTPPlayerBase.setOnSeekCompleteListener(this.mPlayerCallback);
        iTPPlayerBase.setOnVideoSizeChangedListener(this.mPlayerCallback);
        iTPPlayerBase.setOnSubtitleDataListener(this.mPlayerCallback);
        iTPPlayerBase.setOnSubtitleFrameOutListener(this.mPlayerCallback);
        iTPPlayerBase.setOnDetailInfoListener(this.mPlayerCallback);
        iTPPlayerBase.setOnEventRecordListener(this.mPlayerCallback);
        iTPPlayerBase.setOnDemuxerListener(this.mPlayerCallback);
        if (isThumbPlayer()) {
            iTPPlayerBase.setOnVideoFrameOutListener(this.mPlayerCallback);
            iTPPlayerBase.setOnAudioPcmOutputListener(this.mPlayerCallback);
            iTPPlayerBase.setOnVideoProcessOutputListener(this.mPlayerCallback);
            iTPPlayerBase.setOnAudioProcessOutputListener(this.mPlayerCallback);
        }
        if (1 == this.mPlayerInitParams.dataSource().getType()) {
            iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().parcelFileDescriptor());
        } else if (4 == this.mPlayerInitParams.dataSource().getType()) {
            iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().assetFileDescriptor());
        } else if (3 == this.mPlayerInitParams.dataSource().getType()) {
            int i16 = this.mPlayerType;
            if (i16 == 2) {
                iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().getTpUrlDataSource().getSelfPlayerUrl(), this.mPlayerInitParams.dataSource().httpHeaders());
            } else if (i16 == 1) {
                iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().getTpUrlDataSource().getSystemPlayerUrl(), this.mPlayerInitParams.dataSource().httpHeaders());
            }
        } else if (2 == this.mPlayerInitParams.dataSource().getType()) {
            iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().mediaAsset());
        }
        Iterator<TPOptionalParam> it = this.mPlayerInitParams.optionalParams().iterator();
        while (it.hasNext()) {
            iTPPlayerBase.setPlayerOptionalParam(it.next());
        }
        for (int i17 = 0; i17 < this.mPlayerInitParams.getTrackInfos().size(); i17++) {
            TPTrackInfo tPTrackInfo = this.mPlayerInitParams.getTrackInfos().get(i17);
            int i18 = tPTrackInfo.trackType;
            if (i18 == 3) {
                Iterator<TPPlaybackParams.SubtitleAttribute> it5 = this.mPlayerInitParams.subtitleSources().iterator();
                while (true) {
                    if (it5.hasNext()) {
                        TPPlaybackParams.SubtitleAttribute next = it5.next();
                        if (!TextUtils.isEmpty(next.name) && next.name.equals(tPTrackInfo.name)) {
                            iTPPlayerBase.addSubtitleSource(next.url, next.httpHeader, next.mimeType, next.name);
                            break;
                        }
                    }
                }
            } else if (i18 == 2) {
                Iterator<TPPlaybackParams.AudioTrackAttribute> it6 = this.mPlayerInitParams.audioTrackSources().iterator();
                while (true) {
                    if (it6.hasNext()) {
                        TPPlaybackParams.AudioTrackAttribute next2 = it6.next();
                        if (!TextUtils.isEmpty(next2.name) && next2.name.equals(tPTrackInfo.name)) {
                            iTPPlayerBase.addAudioTrackSource(next2.url, next2.httpHeader, next2.name, next2.audioTrackParams);
                            break;
                        }
                    }
                }
            }
        }
        Iterator<TPPlaybackParams.SelectTrackAttribute> it7 = this.mPlayerInitParams.getSelectTrackAttributes().iterator();
        while (it7.hasNext()) {
            TPPlaybackParams.SelectTrackAttribute next3 = it7.next();
            if (next3.trackInfo.isSelected) {
                TPTrackInfo[] trackInfo = iTPPlayerBase.getTrackInfo();
                if (trackInfo == null) {
                    this.mLogger.error("playerTrackInfoList is null.");
                } else {
                    for (int i19 = 0; i19 < trackInfo.length; i19++) {
                        if (next3.trackInfo.name.equals(trackInfo[i19].name)) {
                            iTPPlayerBase.selectTrack(i19, next3.opaque);
                        }
                    }
                }
            }
        }
        if (this.mPlayerInitParams.loopback() != null) {
            iTPPlayerBase.setLoopback(this.mPlayerInitParams.loopback().isLoopback, this.mPlayerInitParams.loopback().startPositionMs, this.mPlayerInitParams.loopback().endPositionMs);
        }
        iTPPlayerBase.setOutputMute(this.mPlayerInitParams.outputMute());
        if (this.mPlayerInitParams.audioGainRatio() != 0.0f) {
            iTPPlayerBase.setAudioGainRatio(this.mPlayerInitParams.audioGainRatio());
        }
        if (this.mPlayerInitParams.speedRatio() != 0.0f) {
            iTPPlayerBase.setPlaySpeedRatio(this.mPlayerInitParams.speedRatio());
        }
        if (!"".equals(this.mPlayerInitParams.audioNormalizeVolumeParams())) {
            iTPPlayerBase.setAudioNormalizeVolumeParams(this.mPlayerInitParams.audioNormalizeVolumeParams());
        }
        if (this.mPlayerInitParams.surface() instanceof SurfaceHolder) {
            iTPPlayerBase.setSurfaceHolder((SurfaceHolder) this.mPlayerInitParams.surface());
        } else if (this.mPlayerInitParams.surface() instanceof Surface) {
            iTPPlayerBase.setSurface((Surface) this.mPlayerInitParams.surface(), this.mPlayerInitParams.surfaceType());
        }
        iTPPlayerBase.setPlayerOptionalParam(new TPOptionalParam().buildQueueInt(204, this.mTpStrategy.strategyForDec()));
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
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.captureVideo(tPCaptureParams, tPCaptureCallBack);
        } else {
            throw new IllegalStateException("error , no player for capture :" + this.mPlayerState);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.configBufferDurationAsync(i16, j16, j17, j18);
        }
        this.mLogger.warn("configBufferDurationAsync, mPlayerBase = null, return !");
        return -1;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void deselectTrack(int i16, long j16) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error : deselectTrack , state invalid");
        }
        TPTrackInfo[] trackInfo = getTrackInfo();
        if (trackInfo == null) {
            this.mLogger.error("fatal err, tpTrackInfos is null");
            return;
        }
        if (i16 < 0 || i16 > trackInfo.length - 1) {
            throw new IllegalArgumentException("error : track not found");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.deselectTrack(i16, j16);
        }
        this.mPlayerInitParams.setDeselectTrackInfo(i16, j16, trackInfo[i16]);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getAutoExpendBufferCount() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getAutoExpendBufferCount();
        }
        this.mLogger.warn("getAutoExpendBufferCount, mPlayerBase = null, return !");
        return -1;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxReadDurationPosMs() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getBufferIOMaxReadDurationPosMs();
        }
        this.mLogger.warn("getBufferIOMaxReadDurationPosMs, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxReadFileOffset() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getBufferIOMaxReadFileOffset();
        }
        this.mLogger.warn("getBufferIOMaxReadFileOffset, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxWriteDurationPosMs() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getBufferIOMaxWriteDurationPosMs();
        }
        this.mLogger.warn("getBufferIOMaxWriteDurationPosMs, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferIOMaxWriteFileOffset() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getBufferIOMaxWriteFileOffset();
        }
        this.mLogger.warn("getBufferIOMaxWriteFileOffset, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferedDurationMs() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getBufferedDurationMs();
        }
        this.mLogger.warn("getBufferedDuration, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getBufferedSize() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getBufferedSize();
        }
        this.mLogger.warn("getBufferedSize, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public int getCurrentPlayClipNo() {
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null) {
            return tPPlaybackInfo.getCurrentPlayClipNo();
        }
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getCurrentPositionMs() {
        if (!this.mStateChecker.validStateCall(12)) {
            TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
            if (tPPlaybackInfo != null) {
                return tPPlaybackInfo.getCurrentPositionMs();
            }
            return 0L;
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null && this.apiCallGetCurrentPositionMs % 10 == 0) {
            this.mLogger.warn("getCurrentPositionMs, mPlayerBase = null, return 0! apiCallGetCurrentPositionMs:" + this.apiCallGetCurrentPositionMs);
            return 0L;
        }
        long currentPositionMs = iTPPlayerBase.getCurrentPositionMs();
        TPPlaybackInfo tPPlaybackInfo2 = this.mTPPlaybackInfo;
        if (tPPlaybackInfo2 != null) {
            tPPlaybackInfo2.setCurrentPositionMs(currentPositionMs);
        }
        return currentPositionMs;
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public int getCurrentState() {
        return this.mPlayerState.state();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDemuxerOffsetInFile() {
        if (!this.mStateChecker.validStateCall(19)) {
            TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
            if (tPPlaybackInfo != null) {
                return tPPlaybackInfo.getDemuxerOffset();
            }
            return -1L;
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            this.mLogger.warn("getDemuxerOffsetInFile, mPlayerBase = null, return 0!");
            return -1L;
        }
        long demuxerOffsetInFile = iTPPlayerBase.getDemuxerOffsetInFile();
        TPPlaybackInfo tPPlaybackInfo2 = this.mTPPlaybackInfo;
        if (tPPlaybackInfo2 != null) {
            tPPlaybackInfo2.setDemuxerOffset(demuxerOffsetInFile);
        }
        return demuxerOffsetInFile;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDurationMs() {
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null && tPPlaybackInfo.getDurationMs() > 0) {
            return this.mTPPlaybackInfo.getDurationMs();
        }
        if (!this.mStateChecker.validStateCall(11)) {
            return 0L;
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            this.mLogger.warn("getDurationMs, mPlayerBase = null, return 0!");
            return 0L;
        }
        long durationMs = iTPPlayerBase.getDurationMs();
        TPPlaybackInfo tPPlaybackInfo2 = this.mTPPlaybackInfo;
        if (tPPlaybackInfo2 != null) {
            tPPlaybackInfo2.setDurationMs(durationMs);
        }
        return durationMs;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPDynamicStatisticParams getDynamicStatisticParams(boolean z16) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            return null;
        }
        return iTPPlayerBase.getDynamicStatisticParams(z16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPGeneralPlayFlowParams getGeneralPlayFlowParams() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            return null;
        }
        return iTPPlayerBase.getGeneralPlayFlowParams();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPlayableDurationMs() {
        if (!this.mStateChecker.validStateCall(12)) {
            return 0L;
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            this.mLogger.warn("getBufferedDurationMs, mPlayerBase = null, return 0!");
            return 0L;
        }
        long playableDurationMs = iTPPlayerBase.getPlayableDurationMs();
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null) {
            tPPlaybackInfo.setPlayableDurationMs(playableDurationMs);
        }
        return playableDurationMs;
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public TPPlaybackInfo getPlaybackInfo() {
        return this.mTPPlaybackInfo;
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public int getPlayerType() {
        return this.mPlayerType;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPProgramInfo[] getProgramInfo() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        return (iTPPlayerBase == null || iTPPlayerBase.getProgramInfo() == null) ? new TPProgramInfo[0] : this.mPlayerBase.getProgramInfo();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPropertyLong(int i16) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getPropertyLong(i16);
        }
        this.mLogger.warn("getPropertyLong, mPlayerBase = null, return !");
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public String getPropertyString(int i16) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getPropertyString(i16);
        }
        this.mLogger.warn("getPropertyString, mPlayerBase = null, return !");
        return "";
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPTrackInfo[] getTrackInfo() {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        return iTPPlayerBase != null ? iTPPlayerBase.getTrackInfo() : (TPTrackInfo[]) this.mPlayerInitParams.getTrackInfos().toArray(new TPTrackInfo[0]);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoHeight() {
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null && tPPlaybackInfo.getHeight() > 0) {
            return (int) this.mTPPlaybackInfo.getHeight();
        }
        if (!this.mStateChecker.validStateCall(13)) {
            this.mLogger.warn("getVideoHeight, state error!");
            return 0;
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            this.mLogger.warn("getVideoHeight, mPlayerBase = null, return 0!");
            return 0;
        }
        int videoHeight = iTPPlayerBase.getVideoHeight();
        TPPlaybackInfo tPPlaybackInfo2 = this.mTPPlaybackInfo;
        if (tPPlaybackInfo2 != null) {
            tPPlaybackInfo2.setHeight(videoHeight);
        }
        return videoHeight;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoWidth() {
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null && tPPlaybackInfo.getWidth() > 0) {
            return (int) this.mTPPlaybackInfo.getWidth();
        }
        if (!this.mStateChecker.validStateCall(13)) {
            this.mLogger.warn("getVideoWidth, state error!");
            return 0;
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            this.mLogger.warn("getVideoWidth, mPlayerBase = null, return 0!");
            return 0;
        }
        int videoWidth = iTPPlayerBase.getVideoWidth();
        TPPlaybackInfo tPPlaybackInfo2 = this.mTPPlaybackInfo;
        if (tPPlaybackInfo2 != null) {
            tPPlaybackInfo2.setWidth(videoWidth);
        }
        return videoWidth;
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public boolean isPlaying() {
        TPPlayerState tPPlayerState = this.mPlayerState;
        return tPPlayerState != null && tPPlayerState.state() == 5;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        this.mPlayerListeners.onStateChange(i16, i17);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void pause() {
        if (!this.mStateChecker.validStateCall(6)) {
            throw new IllegalStateException("error , pause , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            throw new IllegalStateException("error , pause , player is null");
        }
        if (this.mIsReopening) {
            this.mPlayerState.changeState(6);
            return;
        }
        try {
            iTPPlayerBase.pause();
            this.mPlayerState.changeState(6);
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("error , pause ,state invalid");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepare() throws IOException {
        if (!this.mStateChecker.validStateCall(1)) {
            throw new IllegalStateException("error , prepare , state invalid , current state :" + this.mPlayerState);
        }
        if (!this.mPlayerInitParams.validDataSource()) {
            throw new IOException("error , prepare , data source invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.reset();
            this.mPlayerBase.release();
        }
        ITPPlayerBase iTPPlayerBaseCreatePlayerBase = createPlayerBase(selectPlayer(), this.mTPLoggerContext);
        this.mPlayerBase = iTPPlayerBaseCreatePlayerBase;
        if (iTPPlayerBaseCreatePlayerBase == null) {
            throw new RuntimeException("error , create player failed");
        }
        this.mPlayerState.setInnerPlayStateState(3);
        this.mPlayerState.changeState(3);
        this.mPlayerBase.prepare();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepareAsync() {
        if (!this.mStateChecker.validStateCall(1)) {
            throw new IllegalStateException("error , prepare , state invalid , current state :" + this.mPlayerState);
        }
        if (!this.mPlayerInitParams.validDataSource()) {
            throw new IllegalStateException("error , prepare , state invalid , data source invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.reset();
            this.mPlayerBase.release();
        }
        ITPPlayerBase iTPPlayerBaseCreatePlayerBase = createPlayerBase(selectPlayer(), this.mTPLoggerContext);
        this.mPlayerBase = iTPPlayerBaseCreatePlayerBase;
        if (iTPPlayerBaseCreatePlayerBase == null) {
            throw new RuntimeException("error , create player failed");
        }
        this.mPlayerState.setInnerPlayStateState(3);
        this.mPlayerState.changeState(3);
        this.mPlayerBase.prepareAsync();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void release() {
        this.mLogger.info("release, current state :" + this.mPlayerState);
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.release();
            this.mPlayerBase = null;
        }
        this.mPlayerInitParams.reset();
        this.mPlayerListeners.clear();
        this.mTpStrategy = null;
        this.mIsReopening = false;
        this.mPlayerState.changeState(11);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void reopenPlayer() {
        reopenPlayer(this.mPlayerType, 2);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void reset() {
        this.mLogger.info("reset, current state :" + this.mPlayerState);
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.reset();
            this.mPlayerBase.release();
            this.mPlayerBase = null;
        }
        this.mPlayerInitParams.reset();
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null) {
            tPPlaybackInfo.clear();
        }
        this.mTpStrategy = null;
        this.mIsReopening = false;
        this.mPlayerState.changeState(1);
        this.mPlayerState.setLastState(1);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16) {
        if (!this.mStateChecker.validStateCall(9)) {
            throw new IllegalStateException("error , seek to , state invalid , current state :" + this.mPlayerState);
        }
        if (this.mPlayerBase == null) {
            this.mLogger.warn("seekTo, mPlayerBase = null!");
            return;
        }
        if (this.mPlayerState.state() == 7) {
            this.mPlayerState.changeState(5);
        }
        this.mPlayerBase.seekTo(i16);
        ITPInnerRichMediaSynchronizer iTPInnerRichMediaSynchronizer = this.mRichMediaProcessor;
        if (iTPInnerRichMediaSynchronizer != null) {
            try {
                iTPInnerRichMediaSynchronizer.seek(i16);
            } catch (Exception unused) {
                this.mLogger.warn("seekTo, rich media processor seek err.");
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectProgram(int i16, long j16) {
        if (!this.mStateChecker.validStateCall(18)) {
            throw new IllegalStateException("error : selectProgram , state invalid");
        }
        TPProgramInfo[] programInfo = getProgramInfo();
        if (programInfo == null) {
            programInfo = new TPProgramInfo[0];
        }
        if (i16 < 0 || i16 > programInfo.length - 1) {
            throw new IllegalArgumentException("error : program index not found");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.selectProgram(i16, j16);
        }
        this.mPlayerInitParams.setSelectProgramInfo(programInfo[i16]);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectTrack(int i16, long j16) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error : selectTrack , state invalid");
        }
        TPTrackInfo[] trackInfo = getTrackInfo();
        if (trackInfo == null) {
            this.mLogger.error("fatal err, tpTrackInfos is null");
            return;
        }
        if (i16 < 0 || i16 > trackInfo.length - 1) {
            throw new IllegalArgumentException("error : track not found");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.selectTrack(i16, j16);
        }
        this.mPlayerInitParams.addSelectedTrackInfo(i16, j16, trackInfo[i16]);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioGainRatio(float f16) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error , setAudioGainRatio , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setAudioGainRatio(f16);
        } else {
            this.mLogger.info("setAudioGainRatio, mPlayerBase = null!");
        }
        this.mPlayerInitParams.setAudioGainRatio(f16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioNormalizeVolumeParams(String str) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error , setAudioNormalizeVolumeParams , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setAudioNormalizeVolumeParams(str);
        } else {
            this.mLogger.info("setAudioGainRatio, mPlayerBase = null!");
        }
        this.mPlayerInitParams.setAudioNormalizeVolumeParams(str);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error , setLoopback , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setLoopback(z16);
        } else {
            this.mLogger.info("setLoopback, mPlayerBase = null!");
        }
        this.mPlayerInitParams.setLoopback(z16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnAudioPcmOutputListener(ITPPlayerBaseListener.IOnAudioPcmOutListener iOnAudioPcmOutListener) {
        this.mPlayerListeners.setOnAudioPcmOutListener(iOnAudioPcmOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnAudioProcessOutputListener(ITPPlayerBaseListener.IOnAudioProcessOutListener iOnAudioProcessOutListener) {
        this.mPlayerListeners.setOnAudioProcessFrameListener(iOnAudioProcessOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnCompletionListener(ITPPlayerBaseListener.IOnCompletionListener iOnCompletionListener) {
        this.mPlayerListeners.setOnCompletionListener(iOnCompletionListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDemuxerListener(ITPPlayerBaseListener.IOnDemuxerListener iOnDemuxerListener) {
        this.mPlayerListeners.setOnDemuxerListener(iOnDemuxerListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDetailInfoListener(ITPPlayerBaseListener.IOnDetailInfoListener iOnDetailInfoListener) {
        this.mPlayerListeners.setOnDetailInfoListener(iOnDetailInfoListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnErrorListener(ITPPlayerBaseListener.IOnErrorListener iOnErrorListener) {
        this.mPlayerListeners.setOnErrorListener(iOnErrorListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnEventRecordListener(ITPPlayerBaseListener.IOnEventRecordListener iOnEventRecordListener) {
        this.mPlayerListeners.setOnEventRecordListener(iOnEventRecordListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnInfoListener(ITPPlayerBaseListener.IOnInfoListener iOnInfoListener) {
        this.mPlayerListeners.setOnInfoListener(iOnInfoListener);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void setOnPlayerStateChangeListener(ITPPlayerBaseListener.IOnStateChangeListener iOnStateChangeListener) {
        this.mPlayerListeners.setOnStateChangeListener(iOnStateChangeListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnPreparedListener(ITPPlayerBaseListener.IOnPreparedListener iOnPreparedListener) {
        this.mPlayerListeners.setOnPreparedListener(iOnPreparedListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSeekCompleteListener(ITPPlayerBaseListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        this.mPlayerListeners.setOnSeekCompleteListener(iOnSeekCompleteListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSubtitleDataListener(ITPPlayerBaseListener.IOnSubtitleDataListener iOnSubtitleDataListener) {
        this.mPlayerListeners.setOnSubtitleDataListener(iOnSubtitleDataListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnSubtitleFrameOutListener(ITPPlayerBaseListener.IOnSubtitleFrameOutListener iOnSubtitleFrameOutListener) {
        this.mPlayerListeners.setOnSubtitleFrameOutListener(iOnSubtitleFrameOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoFrameOutListener(ITPPlayerBaseListener.IOnVideoFrameOutListener iOnVideoFrameOutListener) {
        this.mPlayerListeners.setOnVideoFrameOutListener(iOnVideoFrameOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoProcessOutputListener(ITPPlayerBaseListener.IOnVideoProcessOutListener iOnVideoProcessOutListener) {
        this.mPlayerListeners.setOnVideoProcessFrameListener(iOnVideoProcessOutListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnVideoSizeChangedListener(ITPPlayerBaseListener.IOnVideoSizeChangedListener iOnVideoSizeChangedListener) {
        this.mPlayerListeners.setOnVideoSizeChangedListener(iOnVideoSizeChangedListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOutputMute(boolean z16) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error , setOutputMute , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setOutputMute(z16);
        } else {
            this.mLogger.info("setOutputMute, mPlayerBase = null!");
        }
        this.mPlayerInitParams.setOutputMute(z16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySharpenSwitch() {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error , setSharpenSwitch , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setPlaySharpenSwitch();
        } else {
            this.mLogger.info("setSharpenSwitch, mPlayerBase = null!");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySpeedRatio(float f16) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error , setPlaySpeedRatio , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setPlaySpeedRatio(f16);
        } else {
            this.mLogger.info("setPlaySpeedRatio, mPlayerBase = null!");
        }
        this.mPlayerInitParams.setSpeedRatio(f16);
        ITPInnerRichMediaSynchronizer iTPInnerRichMediaSynchronizer = this.mRichMediaProcessor;
        if (iTPInnerRichMediaSynchronizer != null) {
            try {
                iTPInnerRichMediaSynchronizer.setPlaybackRate(f16);
            } catch (Exception unused) {
                this.mLogger.warn("setPlaySpeedRatio, rich media processor setPlaySpeedRatio err.");
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("setPlayerOptionalParam , state invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setPlayerOptionalParam(tPOptionalParam);
        }
        this.mPlayerInitParams.addOptionalParams(tPOptionalParam);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void setRichMediaSynchronizer(ITPRichMediaSynchronizer iTPRichMediaSynchronizer) {
        if (iTPRichMediaSynchronizer == null) {
            ITPInnerRichMediaSynchronizer iTPInnerRichMediaSynchronizer = this.mRichMediaProcessor;
            if (iTPInnerRichMediaSynchronizer != null) {
                iTPInnerRichMediaSynchronizer.setInnerListener(null);
            }
            this.mRichMediaProcessor = null;
            return;
        }
        if (iTPRichMediaSynchronizer instanceof ITPInnerRichMediaSynchronizer) {
            ITPInnerRichMediaSynchronizer iTPInnerRichMediaSynchronizer2 = (ITPInnerRichMediaSynchronizer) iTPRichMediaSynchronizer;
            this.mRichMediaProcessor = iTPInnerRichMediaSynchronizer2;
            iTPInnerRichMediaSynchronizer2.setInnerListener(new ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener() { // from class: com.tencent.thumbplayer.adapter.TPPlayerAdapter.1
                public AnonymousClass1() {
                }

                @Override // com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener
                public long onGetCurrentPositionMs(ITPRichMediaSynchronizer iTPRichMediaSynchronizer2) {
                    return TPPlayerAdapter.this.getCurrentPositionMs();
                }
            });
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setSurface(Surface surface, @TPCommonEnum.TPSurfaceType int i16) {
        if (!this.mStateChecker.validStateCall(4)) {
            throw new IllegalStateException("setSurface , state invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setSurface(surface, i16);
        }
        this.mPlayerInitParams.setSurface(surface, i16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setSurfaceHolder(surfaceHolder);
        }
        this.mPlayerInitParams.setSurfaceHolder(surfaceHolder);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void setVideoInfo(TPVideoInfo tPVideoInfo) {
        if (!this.mStateChecker.validStateCall(2)) {
            this.mLogger.error("setVideoInfo state invalid");
        }
        if (tPVideoInfo != null) {
            this.mTPPlaybackInfo.setHeight(tPVideoInfo.getHeight());
            this.mTPPlaybackInfo.setWidth(tPVideoInfo.getWidth());
            this.mTPPlaybackInfo.setDefinition(tPVideoInfo.getDefinition());
            this.mTPPlaybackInfo.setVideoCodedId(tPVideoInfo.getVideoCodecId());
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void start() {
        if (!this.mStateChecker.validStateCall(5)) {
            throw new IllegalStateException("error , start , state invalid , current state :" + this.mPlayerState);
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase == null) {
            throw new IllegalStateException("error , start , player is null");
        }
        try {
            iTPPlayerBase.start();
            this.mPlayerState.changeState(5);
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("error , start ,state invalid");
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void stop() {
        if (!this.mStateChecker.validStateCall(7)) {
            throw new IllegalStateException("error , stop , state invalid , current state :" + this.mPlayerState);
        }
        if (this.mPlayerBase == null) {
            throw new IllegalStateException("error , stop , player is null");
        }
        try {
            try {
                this.mPlayerState.changeState(8);
                this.mPlayerBase.stop();
            } catch (IllegalStateException unused) {
                throw new IllegalStateException("error , stop ,state invalid");
            }
        } finally {
            this.mPlayerState.changeState(9);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchHdrModeWithSurface(Surface surface, int i16, int i17) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.switchHdrModeWithSurface(surface, i16, i17);
        } else {
            this.mLogger.info("setOutputMute, mPlayerBase = null!");
        }
        this.mPlayerInitParams.setSurface(surface, i16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void updateLoggerContext(TPLoggerContext tPLoggerContext) {
        this.mTPLoggerContext.update(tPLoggerContext, TAG);
        this.mLogger.updateContext(this.mTPLoggerContext);
        this.mPlayerListeners.updateTag(this.mTPLoggerContext.getTag());
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.updateLoggerContext(this.mTPLoggerContext);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void updateVideoInfo(TPVideoInfo tPVideoInfo) {
        if (!this.mStateChecker.validStateCall(3)) {
            this.mLogger.error("updateVideoInfo state invalid");
        }
        if (tPVideoInfo != null) {
            this.mTPPlaybackInfo.setHeight(tPVideoInfo.getHeight());
            this.mTPPlaybackInfo.setWidth(tPVideoInfo.getWidth());
            this.mTPPlaybackInfo.setDefinition(tPVideoInfo.getDefinition());
            this.mTPPlaybackInfo.setVideoCodedId(tPVideoInfo.getVideoCodecId());
        }
    }

    private void reopenPlayer(int i16, int i17) {
        if (i17 == 1) {
            this.mPlayerListeners.onInfo(1013, i16, 0L, null);
        } else {
            this.mPlayerListeners.onInfo(200, 0L, 0L, null);
        }
        this.mReopenType = i17;
        TPPlayerState tPPlayerState = this.mPlayerState;
        tPPlayerState.setLastState(tPPlayerState.state());
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            long currentPositionMs = iTPPlayerBase.getCurrentPositionMs();
            this.mLogger.info("switchPlayer, current position:" + currentPositionMs);
            this.mTPPlaybackInfo.setCurrentPositionMs(currentPositionMs);
            this.mTPPlaybackInfo.setPlayableDurationMs(this.mPlayerBase.getPlayableDurationMs());
            this.mPlayerBase.reset();
            this.mPlayerBase.release();
        }
        ITPPlayerBase iTPPlayerBaseCreatePlayerBase = createPlayerBase(i16, this.mTPLoggerContext);
        this.mPlayerBase = iTPPlayerBaseCreatePlayerBase;
        if (iTPPlayerBaseCreatePlayerBase == null) {
            throw new RuntimeException("error , create player failed");
        }
        this.mIsReopening = true;
        this.mLogger.info("switch player to type:" + this.mPlayerType);
        if (this.mTPPlaybackInfo != null) {
            this.mPlayerBase.setPlayerOptionalParam(new TPOptionalParam().buildLong(100, this.mTPPlaybackInfo.getCurrentPositionMs()));
        }
        this.mPlayerState.setInnerPlayStateState(3);
        this.mPlayerBase.prepareAsync();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, Map<String, String> map, String str2, List<TPOptionalParam> list) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error : addAudioTrackSource, state invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.addAudioTrackSource(str, map, str2, list);
        }
        this.mPlayerInitParams.addAudioTrackSource(str, map, str2, list);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, Map<String, String> map, String str2, String str3) {
        if (!this.mStateChecker.validStateCall(3)) {
            throw new IllegalStateException("error : addSubtitleSource, state invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.addSubtitleSource(str, map, str2, str3);
        }
        this.mPlayerInitParams.addSubtitleSource(str, map, str2, str3);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str, Map<String, String> map) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, Map<String, String> map, int i16, long j16) {
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void setDataSource(TPUrlDataSource tPUrlDataSource) {
        setDataSource(tPUrlDataSource, (Map<String, String>) null);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void switchDefinition(TPUrlDataSource tPUrlDataSource, int i16, long j16) {
        String systemPlayerUrl;
        if (this.mStateChecker.validStateCall(17)) {
            this.mPlayerInitParams.setDataSource(tPUrlDataSource, (Map<String, String>) null);
            if (this.mPlayerBase != null) {
                int i17 = this.mPlayerType;
                if (i17 == 2) {
                    systemPlayerUrl = tPUrlDataSource.getSelfPlayerUrl();
                } else {
                    systemPlayerUrl = i17 == 1 ? tPUrlDataSource.getSystemPlayerUrl() : "";
                }
                this.mPlayerBase.switchDefinition(systemPlayerUrl, i16, j16);
                return;
            }
            this.mLogger.warn("switchDefinition, mPlayerBase = null!");
            return;
        }
        throw new IllegalStateException("error , switch definition , state invalid , current state :" + this.mPlayerState);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void setDataSource(TPUrlDataSource tPUrlDataSource, Map<String, String> map) {
        if (this.mStateChecker.validStateCall(2)) {
            this.mPlayerInitParams.setDataSource(tPUrlDataSource, map);
            this.mPlayerState.changeState(2);
            return;
        }
        throw new IllegalStateException("error : setDataSource , state invalid");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16, long j16, long j17) {
        if (this.mStateChecker.validStateCall(3)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.setLoopback(z16, j16, j17);
            } else {
                this.mLogger.info("setLoopback, mPlayerBase = null!");
            }
            this.mPlayerInitParams.setLoopback(z16, j16, j17);
            return;
        }
        throw new IllegalStateException("error , setLoopback , state invalid , current state :" + this.mPlayerState);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ParcelFileDescriptor parcelFileDescriptor) {
        if (!this.mStateChecker.validStateCall(2)) {
            throw new IllegalStateException("error : setDataSource , state invalid");
        }
        if (parcelFileDescriptor != null) {
            this.mPlayerInitParams.setDataSource(parcelFileDescriptor);
            this.mPlayerState.changeState(2);
            return;
        }
        throw new IllegalArgumentException("error : setDataSource , pfd invalid");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16, @TPCommonEnum.TPSeekMode int i17) {
        if (this.mStateChecker.validStateCall(9)) {
            if (this.mPlayerBase != null) {
                if (this.mPlayerState.state() == 7) {
                    this.mPlayerState.changeState(5);
                }
                this.mPlayerBase.seekTo(i16, i17);
                ITPInnerRichMediaSynchronizer iTPInnerRichMediaSynchronizer = this.mRichMediaProcessor;
                if (iTPInnerRichMediaSynchronizer != null) {
                    try {
                        iTPInnerRichMediaSynchronizer.seek(i16);
                        return;
                    } catch (Exception unused) {
                        this.mLogger.warn("seekTo, rich media processor seek err.");
                        return;
                    }
                }
                return;
            }
            this.mLogger.warn("seekTo, mPlayerBase = null!");
            return;
        }
        throw new IllegalStateException("error , seek to , state invalid , current state :" + this.mPlayerState);
    }

    @Override // com.tencent.thumbplayer.adapter.ITPPlayerAdapter
    public void switchDefinition(TPUrlDataSource tPUrlDataSource, Map<String, String> map, int i16, long j16) {
        String systemPlayerUrl;
        if (this.mStateChecker.validStateCall(17)) {
            this.mPlayerInitParams.setDataSource(tPUrlDataSource, map);
            if (this.mPlayerBase != null) {
                int i17 = this.mPlayerType;
                if (i17 == 2) {
                    systemPlayerUrl = tPUrlDataSource.getSelfPlayerUrl();
                } else {
                    systemPlayerUrl = i17 == 1 ? tPUrlDataSource.getSystemPlayerUrl() : "";
                }
                this.mPlayerBase.switchDefinition(systemPlayerUrl, map, i16, j16);
                return;
            }
            this.mLogger.warn("switchDefinition, mPlayerBase = null!");
            return;
        }
        throw new IllegalStateException("error , switch definition , state invalid , current state :" + this.mPlayerState);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        if (!this.mStateChecker.validStateCall(2)) {
            throw new IllegalStateException("error : setDataSource , state invalid");
        }
        if (assetFileDescriptor != null) {
            this.mPlayerInitParams.setDataSource(assetFileDescriptor);
            this.mPlayerState.changeState(2);
            return;
        }
        throw new IllegalArgumentException("error : setDataSource , afd invalid");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ITPMediaAsset iTPMediaAsset) {
        if (!this.mStateChecker.validStateCall(2)) {
            throw new IllegalStateException("error : setDataSource , state invalid");
        }
        if (iTPMediaAsset != null) {
            this.mPlayerInitParams.setDataSource(iTPMediaAsset);
            this.mPlayerState.changeState(2);
            return;
        }
        throw new IllegalArgumentException("error : setDataSource , mediaAsset invalid");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(ITPMediaAsset iTPMediaAsset, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        if (this.mStateChecker.validStateCall(17)) {
            this.mPlayerInitParams.setDataSource(iTPMediaAsset);
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.switchDefinition(iTPMediaAsset, i16, j16);
                return;
            } else {
                this.mLogger.warn("switchDefinition, mPlayerBase = null!");
                return;
            }
        }
        throw new IllegalStateException("error , switch definition , state invalid , current state :" + this.mPlayerState);
    }
}
