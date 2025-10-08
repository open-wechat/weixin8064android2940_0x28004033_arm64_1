package com.tencent.thumbplayer.adapter.player.systemplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.thumbplayer.adapter.TPPlaybackInfo;
import com.tencent.thumbplayer.adapter.TPPlaybackParams;
import com.tencent.thumbplayer.adapter.TPPlayerBaseListeners;
import com.tencent.thumbplayer.adapter.TPPlayerStateStrategy;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBase;
import com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener;
import com.tencent.thumbplayer.api.TPAudioFrameBuffer;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.api.TPCaptureParams;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerState;
import com.tencent.thumbplayer.api.TPPostProcessFrameBuffer;
import com.tencent.thumbplayer.api.TPProgramInfo;
import com.tencent.thumbplayer.api.TPSubtitleData;
import com.tencent.thumbplayer.api.TPTrackInfo;
import com.tencent.thumbplayer.api.TPVideoFrameBuffer;
import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaTrack;
import com.tencent.thumbplayer.api.composition.ITPMediaTrackClip;
import com.tencent.thumbplayer.composition.TPMediaComposition;
import com.tencent.thumbplayer.composition.TPMediaCompositionTrack;
import com.tencent.thumbplayer.composition.TPMediaCompositionTrackClip;
import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;
import com.tencent.thumbplayer.log.TPBaseLogger;
import com.tencent.thumbplayer.log.TPLoggerContext;
import com.tencent.thumbplayer.utils.TPCommonUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPSystemClipPlayer implements ITPPlayerBase {
    private static final String TAG = "TPSystemClipPlayer";
    private boolean isPlayingClip;
    private boolean isSwitchingDef;
    private List<ITPMediaTrackClip> mClipList;
    private Context mContext;
    private int mCurrentClip = 0;
    private TPBaseLogger mLogger;
    private ITPPlayerBase mPlayerBase;
    private TPPlayerBaseCallback mPlayerCallback;
    private TPPlaybackParams mPlayerInitParams;
    private TPPlayerBaseListeners mPlayerListeners;
    private TPPlayerState mPlayerState;
    private TPPlayerStateStrategy mStateChecker;
    private LinkedList<Long> mSwitchingDefTagQueue;
    private TPLoggerContext mTPLoggerContext;
    private TPPlaybackInfo mTPPlaybackInfo;

    public class TPPlayerBaseCallback implements ITPPlayerBaseListener.IOnPreparedListener, ITPPlayerBaseListener.IOnCompletionListener, ITPPlayerBaseListener.IOnInfoListener, ITPPlayerBaseListener.IOnErrorListener, ITPPlayerBaseListener.IOnSeekCompleteListener, ITPPlayerBaseListener.IOnVideoSizeChangedListener, ITPPlayerBaseListener.IOnSubtitleDataListener, ITPPlayerBaseListener.IOnVideoFrameOutListener, ITPPlayerBaseListener.IOnAudioPcmOutListener, ITPPlayerBaseListener.IOnVideoProcessOutListener, ITPPlayerBaseListener.IOnAudioProcessOutListener {
        private TPPlayerBaseCallback() {
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnAudioPcmOutListener
        public void onAudioPcmOut(TPAudioFrameBuffer tPAudioFrameBuffer) {
            TPSystemClipPlayer.this.handleOnAudioFrameOut(tPAudioFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnAudioProcessOutListener
        public TPPostProcessFrameBuffer onAudioProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
            return TPSystemClipPlayer.this.handleOnAudioProcessFrameOut(tPPostProcessFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnCompletionListener
        public void onCompletion() {
            TPSystemClipPlayer.this.handleOnComplete();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnErrorListener
        public void onError(int i16, int i17, long j16, long j17) {
            TPSystemClipPlayer.this.handleOnError(i16, i17, j16, j17);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnInfoListener
        public void onInfo(int i16, long j16, long j17, Object obj) {
            TPSystemClipPlayer.this.handleOnInfo(i16, j16, j17, obj);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnPreparedListener
        public void onPrepared() {
            TPSystemClipPlayer.this.handleOnPrepared();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSeekCompleteListener
        public void onSeekComplete() {
            TPSystemClipPlayer.this.handleOnSeekComplete();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSubtitleDataListener
        public void onSubtitleData(TPSubtitleData tPSubtitleData) {
            TPSystemClipPlayer.this.handleOnSubtitleData(tPSubtitleData);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoFrameOutListener
        public void onVideoFrameOut(TPVideoFrameBuffer tPVideoFrameBuffer) {
            TPSystemClipPlayer.this.handleOnVideoFrameOut(tPVideoFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoProcessOutListener
        public TPPostProcessFrameBuffer onVideoProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
            return TPSystemClipPlayer.this.handleOnVideoProcessFrameOut(tPPostProcessFrameBuffer);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnVideoSizeChangedListener
        public void onVideoSizeChanged(long j16, long j17) {
            TPSystemClipPlayer.this.handleOnVideoSizeChange(j16, j17);
        }
    }

    public TPSystemClipPlayer(Context context, TPLoggerContext tPLoggerContext) {
        TPLoggerContext tPLoggerContext2 = new TPLoggerContext(tPLoggerContext, TAG);
        this.mTPLoggerContext = tPLoggerContext2;
        this.mLogger = new TPBaseLogger(tPLoggerContext2);
        this.mContext = context;
        this.mPlayerState = new TPPlayerState();
        this.mPlayerInitParams = new TPPlaybackParams();
        this.mPlayerCallback = new TPPlayerBaseCallback();
        this.mPlayerListeners = new TPPlayerBaseListeners(this.mLogger.getTag());
        this.mStateChecker = new TPPlayerStateStrategy(this.mPlayerState);
        this.mClipList = new ArrayList();
    }

    private ITPPlayerBase createPlayerBase() {
        TPSystemMediaPlayer tPSystemMediaPlayer = new TPSystemMediaPlayer(this.mContext, this.mTPLoggerContext);
        if (this.mTPPlaybackInfo == null) {
            this.mTPPlaybackInfo = new TPPlaybackInfo();
        }
        setPlayerParamBeforePrepare(tPSystemMediaPlayer);
        return tPSystemMediaPlayer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<ITPMediaTrackClip> getClipListWithAsset(ITPMediaAsset iTPMediaAsset) {
        List allTrackClips;
        boolean z16 = iTPMediaAsset instanceof TPMediaComposition;
        if (!z16 && !(iTPMediaAsset instanceof TPMediaCompositionTrack) && !(iTPMediaAsset instanceof TPMediaCompositionTrackClip)) {
            throw new IllegalStateException("system mediaPlayer : media asset is illegal source!");
        }
        ArrayList arrayList = new ArrayList();
        if (z16) {
            List<ITPMediaTrack> allAVTracks = ((TPMediaComposition) iTPMediaAsset).getAllAVTracks();
            if (TPCommonUtils.isEmpty(allAVTracks) || allAVTracks.get(0) == null) {
                throw new IllegalStateException("empty av tracks when set data source!");
            }
            allTrackClips = allAVTracks.get(0).getAllTrackClips();
        } else if (iTPMediaAsset instanceof TPMediaCompositionTrack) {
            allTrackClips = ((TPMediaCompositionTrack) iTPMediaAsset).getAllTrackClips();
        } else {
            arrayList.add((ITPMediaTrackClip) iTPMediaAsset);
            allTrackClips = arrayList;
        }
        long originalDurationMs = 0;
        for (int i16 = 0; i16 < allTrackClips.size(); i16++) {
            ((ITPMediaTrackClip) allTrackClips.get(i16)).setStartPositionMs(originalDurationMs);
            originalDurationMs += ((ITPMediaTrackClip) allTrackClips.get(i16)).getOriginalDurationMs();
        }
        return allTrackClips;
    }

    private ITPMediaTrackClip getCurrentClip() {
        return this.mClipList.get(this.mCurrentClip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnAudioFrameOut(TPAudioFrameBuffer tPAudioFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onAudioPcmOut(tPAudioFrameBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TPPostProcessFrameBuffer handleOnAudioProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            return this.mPlayerListeners.onAudioProcessFrameOut(tPPostProcessFrameBuffer);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnComplete() {
        if (this.mStateChecker.validStateCallback(2)) {
            if (this.mCurrentClip >= this.mClipList.size() - 1) {
                this.mPlayerState.changeState(7);
                this.mPlayerListeners.onCompletion();
                return;
            }
            try {
                switchPlayer(this.mCurrentClip + 1, 0L);
            } catch (IOException e16) {
                this.mLogger.info("handleOnComplete:" + e16.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnError(int i16, int i17, long j16, long j17) {
        if (this.mStateChecker.validStateCallback(4)) {
            this.mPlayerListeners.onError(i16, i17, j16, j17);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnInfo(int i16, long j16, long j17, Object obj) {
        if (this.mStateChecker.validStateCallback(3)) {
            this.mPlayerListeners.onInfo(i16, j16, j17, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnPrepared() {
        TPPlayerBaseListeners tPPlayerBaseListeners = this.mPlayerListeners;
        if (tPPlayerBaseListeners != null) {
            tPPlayerBaseListeners.onInfo(152, this.mCurrentClip, 0L, null);
        }
        if (!this.isPlayingClip) {
            if (this.mStateChecker.validStateCallback(1)) {
                this.mPlayerState.changeState(4);
                TPPlayerBaseListeners tPPlayerBaseListeners2 = this.mPlayerListeners;
                if (tPPlayerBaseListeners2 != null) {
                    tPPlayerBaseListeners2.onPrepared();
                }
                setPlayerParamAfterPrepared(this.mPlayerBase);
                return;
            }
            return;
        }
        start();
        if (!this.isSwitchingDef || this.mPlayerListeners == null || TPCommonUtils.isEmpty(this.mSwitchingDefTagQueue)) {
            return;
        }
        Long lPoll = this.mSwitchingDefTagQueue.poll();
        if (lPoll != null) {
            this.mPlayerListeners.onInfo(3, lPoll.longValue(), 0L, null);
        }
        this.isSwitchingDef = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnSeekComplete() {
        if (this.mStateChecker.validStateCallback(5)) {
            if (this.mPlayerState.is(7)) {
                start();
            }
            this.mPlayerListeners.onSeekComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnSubtitleData(TPSubtitleData tPSubtitleData) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onSubtitleData(tPSubtitleData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnVideoFrameOut(TPVideoFrameBuffer tPVideoFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            this.mPlayerListeners.onVideoFrameOut(tPVideoFrameBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TPPostProcessFrameBuffer handleOnVideoProcessFrameOut(TPPostProcessFrameBuffer tPPostProcessFrameBuffer) {
        if (this.mStateChecker.validStateCallback(7)) {
            return this.mPlayerListeners.onVideoProcessFrameOut(tPPostProcessFrameBuffer);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnVideoSizeChange(long j16, long j17) {
        if (this.mStateChecker.validStateCallback(6)) {
            this.mTPPlaybackInfo.setHeight(j17);
            this.mTPPlaybackInfo.setWidth(j16);
            this.mPlayerListeners.onVideoSizeChanged(j16, j17);
        }
    }

    private void selectClipPlayer(int i16) {
        for (int i17 = 0; i17 < this.mClipList.size(); i17++) {
            long j16 = i16;
            if (this.mClipList.get(i17).getStartPositionMs() <= j16 && j16 <= this.mClipList.get(i17).getStartPositionMs() + this.mClipList.get(i17).getOriginalDurationMs()) {
                try {
                    switchPlayer(i17, j16 - this.mClipList.get(i17).getStartPositionMs());
                } catch (IOException e16) {
                    this.mLogger.info("selectClipPlayer:" + e16.toString());
                }
            }
        }
    }

    private void setPlayerParamAfterPrepared(ITPPlayerBase iTPPlayerBase) {
        TPTrackInfo[] trackInfo = getTrackInfo();
        if (trackInfo == null) {
            return;
        }
        for (int i16 = 0; i16 < trackInfo.length; i16++) {
            if (trackInfo[i16].equals(this.mPlayerInitParams.getTrackInfoByType(trackInfo[i16].getTrackType()))) {
                iTPPlayerBase.selectTrack(i16, -1L);
            }
        }
    }

    private void setPlayerParamBeforePrepare(ITPPlayerBase iTPPlayerBase) {
        if (1 == this.mPlayerInitParams.dataSource().getType()) {
            iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().parcelFileDescriptor());
        } else if (4 == this.mPlayerInitParams.dataSource().getType()) {
            iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().assetFileDescriptor());
        }
        if (this.mPlayerInitParams.dataSource().getType() == 0) {
            iTPPlayerBase.setDataSource(this.mPlayerInitParams.dataSource().url(), this.mPlayerInitParams.dataSource().httpHeaders());
        }
        Iterator<TPOptionalParam> it = this.mPlayerInitParams.optionalParams().iterator();
        while (it.hasNext()) {
            iTPPlayerBase.setPlayerOptionalParam(it.next());
        }
        for (TPPlaybackParams.SubtitleAttribute subtitleAttribute : this.mPlayerInitParams.subtitleSources()) {
            iTPPlayerBase.addSubtitleSource(subtitleAttribute.url, subtitleAttribute.httpHeader, subtitleAttribute.mimeType, subtitleAttribute.name);
        }
        for (TPPlaybackParams.AudioTrackAttribute audioTrackAttribute : this.mPlayerInitParams.audioTrackSources()) {
            iTPPlayerBase.addAudioTrackSource(audioTrackAttribute.url, audioTrackAttribute.httpHeader, audioTrackAttribute.name, audioTrackAttribute.audioTrackParams);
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
        if (this.mPlayerInitParams.surface() instanceof SurfaceHolder) {
            iTPPlayerBase.setSurfaceHolder((SurfaceHolder) this.mPlayerInitParams.surface());
        } else if (this.mPlayerInitParams.surface() instanceof Surface) {
            iTPPlayerBase.setSurface((Surface) this.mPlayerInitParams.surface(), this.mPlayerInitParams.surfaceType());
        }
        iTPPlayerBase.setOnInfoListener(this.mPlayerCallback);
        iTPPlayerBase.setOnPreparedListener(this.mPlayerCallback);
        iTPPlayerBase.setOnCompletionListener(this.mPlayerCallback);
        iTPPlayerBase.setOnErrorListener(this.mPlayerCallback);
        iTPPlayerBase.setOnSeekCompleteListener(this.mPlayerCallback);
        iTPPlayerBase.setOnVideoSizeChangedListener(this.mPlayerCallback);
        iTPPlayerBase.setOnSubtitleDataListener(this.mPlayerCallback);
    }

    private void switchPlayer(int i16, long j16) {
        this.mLogger.debug("switchPlayer: clipNo:" + i16 + "   startPostion:" + j16);
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.release();
        }
        this.isPlayingClip = true;
        this.mCurrentClip = i16;
        this.mPlayerInitParams.setDataSource(this.mClipList.get(i16).getFilePath(), this.mClipList.get(this.mCurrentClip).getHttpHeader());
        ITPPlayerBase iTPPlayerBaseCreatePlayerBase = createPlayerBase();
        this.mPlayerBase = iTPPlayerBaseCreatePlayerBase;
        if (iTPPlayerBaseCreatePlayerBase == null) {
            throw new RuntimeException("error , create player failed");
        }
        this.mPlayerBase.setPlayerOptionalParam(new TPOptionalParam().buildLong(100, j16));
        this.mPlayerBase.prepare();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, String str2, List<TPOptionalParam> list) {
        this.mLogger.error("addAudioTrackSource not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, String str2, String str3) {
        this.mLogger.error("addSubtitleSource not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void captureVideo(TPCaptureParams tPCaptureParams, TPCaptureCallBack tPCaptureCallBack) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.captureVideo(tPCaptureParams, tPCaptureCallBack);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        return 0;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void deselectTrack(int i16, long j16) {
        this.mLogger.error("deselectTrack not supported.");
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
        long originalDurationMs = 0;
        for (int i16 = 0; i16 < this.mClipList.size() && i16 < this.mCurrentClip; i16++) {
            originalDurationMs += this.mClipList.get(i16).getOriginalDurationMs();
        }
        return !this.mStateChecker.validStateCall(12) ? originalDurationMs : originalDurationMs + this.mPlayerBase.getCurrentPositionMs();
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDemuxerOffsetInFile() {
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getDurationMs() {
        Iterator<ITPMediaTrackClip> it = this.mClipList.iterator();
        long originalDurationMs = 0;
        while (it.hasNext()) {
            originalDurationMs += it.next().getOriginalDurationMs();
        }
        return originalDurationMs;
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
        if (this.mStateChecker.validStateCall(15)) {
            return this.mPlayerBase.getPlayableDurationMs();
        }
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo != null) {
            return tPPlaybackInfo.getPlayableDurationMs();
        }
        return 0L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPProgramInfo[] getProgramInfo() {
        this.mLogger.error("getProgramInfo not supported.");
        return new TPProgramInfo[0];
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public long getPropertyLong(int i16) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            return iTPPlayerBase.getPropertyLong(i16);
        }
        return -1L;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public String getPropertyString(int i16) {
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        return iTPPlayerBase != null ? iTPPlayerBase.getPropertyString(i16) : "";
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public TPTrackInfo[] getTrackInfo() {
        this.mLogger.error("getTrackInfo not supported.");
        return new TPTrackInfo[0];
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoHeight() {
        long height;
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo == null) {
            return 0;
        }
        if (tPPlaybackInfo.getHeight() > 0) {
            height = this.mTPPlaybackInfo.getHeight();
        } else {
            if (!this.mStateChecker.validStateCall(13)) {
                return 0;
            }
            this.mTPPlaybackInfo.setHeight(this.mPlayerBase.getVideoHeight());
            height = this.mTPPlaybackInfo.getHeight();
        }
        return (int) height;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public int getVideoWidth() {
        long width;
        TPPlaybackInfo tPPlaybackInfo = this.mTPPlaybackInfo;
        if (tPPlaybackInfo == null) {
            return 0;
        }
        if (tPPlaybackInfo.getWidth() > 0) {
            width = this.mTPPlaybackInfo.getWidth();
        } else {
            if (!this.mStateChecker.validStateCall(13)) {
                return 0;
            }
            this.mTPPlaybackInfo.setWidth(this.mPlayerBase.getVideoWidth());
            width = this.mTPPlaybackInfo.getWidth();
        }
        return (int) width;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void pause() {
        if (this.mStateChecker.validStateCall(6)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase == null) {
                throw new IllegalStateException("error , pause , player is null");
            }
            try {
                iTPPlayerBase.pause();
                this.mPlayerState.changeState(6);
            } catch (IllegalStateException unused) {
                throw new IllegalStateException("error , pause ,state invalid");
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepare() throws IOException {
        if (this.mStateChecker.validStateCall(1)) {
            if (!this.mPlayerInitParams.validDataSource()) {
                throw new IOException("error , prepare , data source invalid");
            }
            ITPPlayerBase iTPPlayerBaseCreatePlayerBase = createPlayerBase();
            this.mPlayerBase = iTPPlayerBaseCreatePlayerBase;
            if (iTPPlayerBaseCreatePlayerBase == null) {
                throw new RuntimeException("error , create player failed");
            }
            this.mPlayerState.changeState(3);
            this.mPlayerBase.prepare();
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void prepareAsync() {
        if (this.mStateChecker.validStateCall(1)) {
            if (!this.mPlayerInitParams.validDataSource()) {
                throw new IllegalStateException("error , prepare , state invalid , data source invalid");
            }
            ITPPlayerBase iTPPlayerBaseCreatePlayerBase = createPlayerBase();
            this.mPlayerBase = iTPPlayerBaseCreatePlayerBase;
            if (iTPPlayerBaseCreatePlayerBase == null) {
                throw new RuntimeException("error , create player failed");
            }
            this.mPlayerState.changeState(3);
            this.mPlayerBase.prepareAsync();
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void release() {
        this.mLogger.info("release, current state:" + this.mPlayerState);
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.release();
            this.mPlayerBase = null;
        }
        this.mPlayerInitParams.reset();
        this.mPlayerListeners.clear();
        this.mPlayerState.changeState(11);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void reset() {
        this.mLogger.info("reset, current state:" + this.mPlayerState);
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.reset();
        }
        this.mPlayerInitParams.reset();
        this.mPlayerListeners.clear();
        this.mPlayerState.changeState(1);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16) {
        if (this.mStateChecker.validStateCall(9)) {
            long j16 = i16;
            if (j16 < getCurrentClip().getStartPositionMs() || j16 > getCurrentClip().getStartPositionMs() + getCurrentClip().getOriginalDurationMs()) {
                selectClipPlayer(i16);
                return;
            }
            if (this.mPlayerBase != null) {
                this.mLogger.debug("seek to:" + i16);
                this.mPlayerBase.seekTo((int) (j16 - getCurrentClip().getStartPositionMs()));
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectProgram(int i16, long j16) {
        this.mLogger.error("selectProgram not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void selectTrack(int i16, long j16) {
        this.mLogger.error("selectTrack not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioGainRatio(float f16) {
        if (this.mStateChecker.validStateCall(3)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.setAudioGainRatio(f16);
            }
            this.mPlayerInitParams.setAudioGainRatio(f16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setAudioNormalizeVolumeParams(String str) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str) {
        setDataSource(str, null);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16) {
        if (this.mStateChecker.validStateCall(3)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.setLoopback(z16);
            }
            this.mPlayerInitParams.setLoopback(z16);
        }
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
        this.mPlayerListeners.setOnCompletionListener(iOnCompletionListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDemuxerListener(ITPPlayerBaseListener.IOnDemuxerListener iOnDemuxerListener) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnDetailInfoListener(ITPPlayerBaseListener.IOnDetailInfoListener iOnDetailInfoListener) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnErrorListener(ITPPlayerBaseListener.IOnErrorListener iOnErrorListener) {
        this.mPlayerListeners.setOnErrorListener(iOnErrorListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnEventRecordListener(ITPPlayerBaseListener.IOnEventRecordListener iOnEventRecordListener) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOnInfoListener(ITPPlayerBaseListener.IOnInfoListener iOnInfoListener) {
        this.mPlayerListeners.setOnInfoListener(iOnInfoListener);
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
        this.mPlayerListeners.setOnVideoSizeChangedListener(iOnVideoSizeChangedListener);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setOutputMute(boolean z16) {
        if (this.mStateChecker.validStateCall(3)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.setOutputMute(z16);
            }
            this.mPlayerInitParams.setOutputMute(z16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySharpenSwitch() {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlaySpeedRatio(float f16) {
        if (this.mStateChecker.validStateCall(3)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.setPlaySpeedRatio(f16);
            }
            this.mPlayerInitParams.setSpeedRatio(f16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setPlayerOptionalParam(TPOptionalParam tPOptionalParam) {
        if (tPOptionalParam.getKey() == 100) {
            int i16 = (int) tPOptionalParam.getParamLong().value;
            this.mLogger.debug("start position:" + i16);
            for (int i17 = 0; i17 < this.mClipList.size(); i17++) {
                long j16 = i16;
                if (this.mClipList.get(i17).getStartPositionMs() <= j16 && j16 <= this.mClipList.get(i17).getStartPositionMs() + this.mClipList.get(i17).getOriginalDurationMs()) {
                    this.mCurrentClip = i17;
                    this.mPlayerInitParams.setDataSource(this.mClipList.get(i17).getFilePath());
                    tPOptionalParam.getParamLong().value = j16 - this.mClipList.get(i17).getStartPositionMs();
                }
            }
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setPlayerOptionalParam(tPOptionalParam);
        }
        this.mPlayerInitParams.addOptionalParams(tPOptionalParam);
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
        if (!this.mStateChecker.validStateCall(4)) {
            throw new IllegalStateException("setSurfaceHolder , state invalid");
        }
        ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
        if (iTPPlayerBase != null) {
            iTPPlayerBase.setSurfaceHolder(surfaceHolder);
        }
        this.mPlayerInitParams.setSurfaceHolder(surfaceHolder);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void start() {
        if (this.mStateChecker.validStateCall(5)) {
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
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void stop() {
        if (this.mStateChecker.validStateCall(7)) {
            if (this.mPlayerBase == null) {
                throw new IllegalStateException("error , stop , player is null");
            }
            try {
                try {
                    this.mPlayerState.changeState(8);
                    this.mPlayerBase.stop();
                } catch (IllegalStateException unused) {
                    throw new IllegalStateException("error , pause ,state invalid");
                }
            } finally {
                this.mPlayerState.changeState(9);
            }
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
        }
        this.mPlayerInitParams.setSurface(surface, i16);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void updateLoggerContext(TPLoggerContext tPLoggerContext) {
        this.mLogger.updateContext(new TPLoggerContext(tPLoggerContext, TAG));
        TPPlayerBaseListeners tPPlayerBaseListeners = this.mPlayerListeners;
        if (tPPlayerBaseListeners == null || tPLoggerContext == null) {
            return;
        }
        tPPlayerBaseListeners.updateTag(this.mLogger.getTPLoggerContext().getTag());
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addAudioTrackSource(String str, Map<String, String> map, String str2, List<TPOptionalParam> list) {
        this.mLogger.error("addAudioTrackSource not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void addSubtitleSource(String str, Map<String, String> map, String str2, String str3) {
        this.mLogger.error("addSubtitleSource not supported.");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(String str, Map<String, String> map) {
        this.mPlayerInitParams.setDataSource(str, map);
        this.mPlayerState.changeState(2);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(String str, Map<String, String> map, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void switchDefinition(ITPMediaAsset iTPMediaAsset, @TPCommonEnum.TPSwitchDefMode int i16, long j16) {
        List<ITPMediaTrackClip> clipListWithAsset = getClipListWithAsset(iTPMediaAsset);
        if (!TPCommonUtils.isEmpty(clipListWithAsset)) {
            long currentPositionMs = getCurrentPositionMs();
            try {
                this.mClipList = clipListWithAsset;
                this.isSwitchingDef = true;
                if (TPCommonUtils.isEmpty(this.mSwitchingDefTagQueue)) {
                    this.mSwitchingDefTagQueue = new LinkedList<>();
                }
                this.mSwitchingDefTagQueue.offer(Long.valueOf(j16));
                this.mLogger.info("try to switch definition with system clip player, current clipNo:" + this.mCurrentClip);
                selectClipPlayer((int) currentPositionMs);
                return;
            } catch (Exception e16) {
                this.mLogger.printException(e16);
                throw new IllegalStateException("exception when system clip player switch definition!");
            }
        }
        throw new IllegalStateException("exception when switch Definition with clip mediaAsset empty source!");
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ParcelFileDescriptor parcelFileDescriptor) {
        this.mPlayerInitParams.setDataSource(parcelFileDescriptor);
        this.mPlayerState.changeState(2);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setLoopback(boolean z16, long j16, long j17) {
        if (this.mStateChecker.validStateCall(3)) {
            ITPPlayerBase iTPPlayerBase = this.mPlayerBase;
            if (iTPPlayerBase != null) {
                iTPPlayerBase.setLoopback(z16, j16, j17);
            }
            this.mPlayerInitParams.setLoopback(z16, j16, j17);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        this.mPlayerInitParams.setDataSource(assetFileDescriptor);
        this.mPlayerState.changeState(2);
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void seekTo(int i16, @TPCommonEnum.TPSeekMode int i17) {
        if (this.mStateChecker.validStateCall(9)) {
            long j16 = i16;
            if (j16 >= getCurrentClip().getStartPositionMs() && j16 <= getCurrentClip().getStartPositionMs() + getCurrentClip().getOriginalDurationMs()) {
                if (this.mPlayerBase != null) {
                    this.mLogger.debug("seek to:" + i16 + "/mode=" + i17);
                    this.mPlayerBase.seekTo((int) (j16 - getCurrentClip().getStartPositionMs()), i17);
                    return;
                }
                return;
            }
            selectClipPlayer(i16);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBase
    public void setDataSource(ITPMediaAsset iTPMediaAsset) {
        List<ITPMediaTrackClip> clipListWithAsset = getClipListWithAsset(iTPMediaAsset);
        try {
            this.mClipList = clipListWithAsset;
            this.mPlayerInitParams.setDataSource(clipListWithAsset.get(this.mCurrentClip).getFilePath(), this.mClipList.get(this.mCurrentClip).getHttpHeader());
            this.mPlayerState.changeState(2);
        } catch (Exception e16) {
            this.mLogger.printException(e16);
            throw new IllegalStateException("exception when system clip player set data source!");
        }
    }
}
