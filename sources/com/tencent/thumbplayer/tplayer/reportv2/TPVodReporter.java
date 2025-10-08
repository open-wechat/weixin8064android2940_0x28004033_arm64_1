package com.tencent.thumbplayer.tplayer.reportv2;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.thumbplayer.api.TPDrmInfo;
import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;
import com.tencent.thumbplayer.event.TPPlayerEventInfo;
import com.tencent.thumbplayer.tplayer.reportv2.TPVodReportParamRecord;
import com.tencent.thumbplayer.tplayer.reportv2.data.TPCommonParams;
import com.tencent.thumbplayer.tplayer.reportv2.data.vod.TPVodBufferingParams;
import com.tencent.thumbplayer.tplayer.reportv2.data.vod.TPVodDrmParams;
import com.tencent.thumbplayer.tplayer.reportv2.data.vod.TPVodEndParams;
import com.tencent.thumbplayer.tplayer.reportv2.data.vod.TPVodFirstLoadParams;
import com.tencent.thumbplayer.tplayer.reportv2.data.vod.TPVodPlayFlowParams;
import com.tencent.thumbplayer.tplayer.reportv2.data.vod.TPVodSelectTrackParams;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPVodReporter extends TPBaseReporter {
    private static final int BUFFERING_DURATION_THRESHOLD_MS = 1200;
    private static final int PLAYER_END_NO_ERROR = 0;
    private static final String TAG = "TPVodReporter";
    private boolean mIsPlayDone = true;
    private boolean mIsSeeking = false;
    private boolean mIsBuffering = false;
    private boolean mIsPausing = false;
    private TPVodReportParamRecord mReportParamRecord = new TPVodReportParamRecord();

    private void fillDynamicStatisticFlowParams(TPVodPlayFlowParams tPVodPlayFlowParams, TPDynamicStatisticParams tPDynamicStatisticParams) {
        tPVodPlayFlowParams.setMaxStreamBitrateKbps(tPDynamicStatisticParams.mMaxVideoStreamBitrate);
        tPVodPlayFlowParams.setAvgStreamBitrateKbps(tPDynamicStatisticParams.mAvgVideoStreamBitrate);
        tPVodPlayFlowParams.setMinStreamBitrateKbps(tPDynamicStatisticParams.mMinVideoStreamBitrate);
        tPVodPlayFlowParams.setMaxVideoDecodeCostTimeMs(tPDynamicStatisticParams.mMaxVideoDecodeCostTimeMs);
        tPVodPlayFlowParams.setAvgVideoDecodeCostTimeMs(tPDynamicStatisticParams.mAvgVideoDecodeCostTimeMs);
        tPVodPlayFlowParams.setMinVideoDecodeCostTimeMs(tPDynamicStatisticParams.mMinVideoDecodeCostTimeMs);
        tPVodPlayFlowParams.setVideoDecodeFrameTotalCount(tPDynamicStatisticParams.mVideoDecodeFrameCount);
        tPVodPlayFlowParams.setVideoRenderFrameTotalCount(tPDynamicStatisticParams.mVideoRenderFrameCount);
    }

    private void fillGeneralPlayFlowParams(TPVodPlayFlowParams tPVodPlayFlowParams, TPGeneralPlayFlowParams tPGeneralPlayFlowParams) {
        tPVodPlayFlowParams.setCoreApiPrepareTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mCoreApiPrepareTimeMs);
        tPVodPlayFlowParams.setCoreSchedulingThreadPrepareTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mCoreSchedulingThreadPrepareTimeMs);
        tPVodPlayFlowParams.setDemuxerThreadPrepareTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mDemuxerThreadPrepareTimeMs);
        tPVodPlayFlowParams.setDemuxerOpenFileSTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mDemuxerOpenFileSTimeMs);
        tPVodPlayFlowParams.setDemuxerOpenFileEtimems(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mCoreApiPrepareTimeMs);
        tPVodPlayFlowParams.setInitFirstClipPositionETimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mInitFirstClipPositionETimeMs);
        tPVodPlayFlowParams.setFirstVideoPacketReadETimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mFirstVideoPacketReadETimeMs);
        tPVodPlayFlowParams.setFirstAudioPacketReadETimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mFirstAudioPacketReadETimeMs);
        tPVodPlayFlowParams.setDemuxerThreadOnPreparedTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mDemuxerThreadOnPreparedTimeMs);
        tPVodPlayFlowParams.setCoreSchedulingThreadOnPreparedTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mCoreSchedulingThreadOnPreparedTimeMs);
        tPVodPlayFlowParams.setVideoDecoderOpenedTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mVideoDecoderOpenedTimeMs);
        tPVodPlayFlowParams.setFirstVideoFrameRenderETimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mFirstVideoFrameRenderETimeMs);
        tPVodPlayFlowParams.setAudioDecoderOpenedTimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mAudioDecoderOpenedTimeMs);
        tPVodPlayFlowParams.setFirstAudioFrameRenderETimeMs(tPGeneralPlayFlowParams.mPlayerGeneralTrackingParams.mFirstAudioFrameRenderETimeMs);
    }

    private void fillPlayerEndConfigParams(TPVodEndParams tPVodEndParams, TPGeneralPlayFlowParams tPGeneralPlayFlowParams) {
        tPVodEndParams.setVideoDecoderType(tPGeneralPlayFlowParams.mPlayerBaseMediaParams.mVideoDecoderType);
        tPVodEndParams.setAudioDecoderType(tPGeneralPlayFlowParams.mPlayerBaseMediaParams.mAudioDecoderType);
        tPVodEndParams.setVideoRenderType(tPGeneralPlayFlowParams.mPlayerBaseMediaParams.mVideoRenderType);
        tPVodEndParams.setAudioRenderType(tPGeneralPlayFlowParams.mPlayerBaseMediaParams.mAudioRenderType);
        tPVodEndParams.setDemuxerType(tPGeneralPlayFlowParams.mPlayerBaseMediaParams.mDemuxerType);
    }

    private TPVodDrmParams getVodDrmParams(TPDrmInfo tPDrmInfo) {
        TPVodDrmParams tPVodDrmParams = new TPVodDrmParams();
        tPVodDrmParams.setDrmAbility(tPDrmInfo.drmAbility);
        tPVodDrmParams.setSupportSecureDecoder(tPDrmInfo.drmSupportSecureDecoder);
        tPVodDrmParams.setSupportSecureDecrypt(tPDrmInfo.drmSupportSecureDecrypt);
        tPVodDrmParams.setSecureLevel(tPDrmInfo.drmSecureLevel);
        tPVodDrmParams.setComponentName(tPDrmInfo.drmComponentName);
        tPVodDrmParams.setDrmType(tPDrmInfo.drmType);
        tPVodDrmParams.setPrepareSTimeMs(tPDrmInfo.drmPrepareStartTimeMs);
        tPVodDrmParams.setPrepareETimeMs(tPDrmInfo.drmPrepareEndTimeMs);
        tPVodDrmParams.setOpenSessionSTimeMs(tPDrmInfo.drmOpenSessionStartTimeMs);
        tPVodDrmParams.setOpenSessionETimeMs(tPDrmInfo.drmOpenSessionEndTimeMs);
        tPVodDrmParams.setGetProvisionReqSTimeMs(tPDrmInfo.drmGetProvisionReqStartTimeMs);
        tPVodDrmParams.setGetProvisionReqETimeMs(tPDrmInfo.drmGetProvisionReqEndTimeMs);
        tPVodDrmParams.setSendProvisionReqTimeMs(tPDrmInfo.drmSendProvisionReqTimeMs);
        tPVodDrmParams.setRecvProvisionRespTimeMs(tPDrmInfo.drmRecvProvisionRespTimeMs);
        tPVodDrmParams.setProvideProvisionRespSTimeMs(tPDrmInfo.drmProvideProvisionRespStartTimeMs);
        tPVodDrmParams.setProvideProvisionRespETimeMs(tPDrmInfo.drmProvideProvisionRespEndTimeMs);
        tPVodDrmParams.setGetKeyReqSTimeMs(tPDrmInfo.drmGetKeyReqStartTimeMs);
        tPVodDrmParams.setGetKeyReqETimeMs(tPDrmInfo.drmGetKeyReqEndTimeMs);
        tPVodDrmParams.setSendKeyReqTimeMs(tPDrmInfo.drmSendKeyReqTimeMs);
        tPVodDrmParams.setRecvKeyRespTimeMs(tPDrmInfo.drmRecvKeyRespTimeMs);
        tPVodDrmParams.setProvideKeyRespSTimeMs(tPDrmInfo.drmProvideKeyRespStartTimeMs);
        tPVodDrmParams.setProvideKeyRespETimeMs(tPDrmInfo.drmProvideKeyRespEndTimeMs);
        this.mReportUtils.updateCommonParams(this.mReportParamRecord.mCommonParams);
        TPCommonParams tPCommonParams = this.mReportParamRecord.mCommonParams;
        int i16 = this.mReportEventSeq;
        this.mReportEventSeq = i16 + 1;
        tPCommonParams.setSeq(i16);
        tPVodDrmParams.copyCommonParams(this.mReportParamRecord.mCommonParams);
        return tPVodDrmParams;
    }

    private TPVodEndParams getVodEndParams(long j16, int i16, TPGeneralPlayFlowParams tPGeneralPlayFlowParams) {
        TPVodEndParams tPVodEndParams = new TPVodEndParams();
        TPVodReportParamRecord tPVodReportParamRecord = this.mReportParamRecord;
        long j17 = j16 - tPVodReportParamRecord.mPlayerFirstStartOccurElapsedTimeMs;
        tPVodReportParamRecord.mRetentionDurationMs = j17;
        tPVodEndParams.setRetentionDurationMs(j17);
        tPVodEndParams.setErrorCode(i16);
        tPVodEndParams.setTSeekCount(this.mReportParamRecord.mSeekTotalCount);
        tPVodEndParams.setTSeekBufferingCount(this.mReportParamRecord.mSeekBufferingTotalCount);
        tPVodEndParams.setTSeekBufferingDurationMs(this.mReportParamRecord.mSeekBufferingTotalDurationMs);
        tPVodEndParams.setTSecondBufferingCount(this.mReportParamRecord.mBufferingTotalCount);
        tPVodEndParams.setTSecondBufferingDurationMs(this.mReportParamRecord.mBufferingTotalDurationMs);
        fillPlayerEndConfigParams(tPVodEndParams, tPGeneralPlayFlowParams);
        TPCommonParams tPCommonParams = this.mReportParamRecord.mCommonParams;
        int i17 = this.mReportEventSeq;
        this.mReportEventSeq = i17 + 1;
        tPCommonParams.setSeq(i17);
        this.mReportUtils.updateCommonParams(this.mReportParamRecord.mCommonParams);
        tPVodEndParams.copyCommonParams(this.mReportParamRecord.mCommonParams);
        return tPVodEndParams;
    }

    private TPVodPlayFlowParams getVodPlayFlowParams(TPGeneralPlayFlowParams tPGeneralPlayFlowParams, TPDynamicStatisticParams tPDynamicStatisticParams) {
        TPVodPlayFlowParams tPVodPlayFlowParams = new TPVodPlayFlowParams();
        tPVodPlayFlowParams.setTPSetDataSourceTimeMs(this.mReporterInitParams.mTPSetDataSourceTimeMs);
        tPVodPlayFlowParams.setConvertDataSourceETimeMs(this.mReporterInitParams.mConvertDataSourceETimeMs);
        tPVodPlayFlowParams.setTPPrepareTimeMs(this.mReporterInitParams.mTPPrepareStartOccurElapsedTimeMs);
        tPVodPlayFlowParams.setTPOnPreparedTimeMs(this.mReportParamRecord.mPrepareEndOccurElapsedTimeMs);
        fillGeneralPlayFlowParams(tPVodPlayFlowParams, tPGeneralPlayFlowParams);
        fillDynamicStatisticFlowParams(tPVodPlayFlowParams, tPDynamicStatisticParams);
        this.mReportUtils.updateCommonParams(this.mReportParamRecord.mCommonParams);
        TPCommonParams tPCommonParams = this.mReportParamRecord.mCommonParams;
        int i16 = this.mReportEventSeq;
        this.mReportEventSeq = i16 + 1;
        tPCommonParams.setSeq(i16);
        tPVodPlayFlowParams.copyCommonParams(this.mReportParamRecord.mCommonParams);
        return tPVodPlayFlowParams;
    }

    private void onAppBackground() {
        TPLogUtil.i(TAG, "onAppBackground");
        if (this.mIsPlayDone) {
            return;
        }
        cacheReport(TPReportEventId.TP_REPORT_EVENT_VOD_FLOW, getVodPlayFlowParams(getGeneralPlayFlowParamsFromCore(), getDynamicStatisticParamsFromCore(false)));
        cacheReport(TPReportEventId.TP_REPORT_EVENT_VOD_END, getVodEndParams(SystemClock.elapsedRealtime(), 0, getGeneralPlayFlowParamsFromCore()));
    }

    private void onAppForeground() {
        TPLogUtil.i(TAG, "onAppForeground");
        removeCachedReports(this.mReportParamRecord.mCommonParams.getFlowId());
    }

    private void onBufferingEnd(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.BufferingEndEventInfo)) {
            TPLogUtil.e(TAG, "onBufferingEnd fail:params is not match");
            return;
        }
        TPPlayerEventInfo.BufferingEndEventInfo bufferingEndEventInfo = (TPPlayerEventInfo.BufferingEndEventInfo) baseEventInfo;
        this.mIsBuffering = false;
        if (this.mIsSeeking) {
            return;
        }
        long eventTimeSinceBootMs = bufferingEndEventInfo.getEventTimeSinceBootMs() - this.mReportParamRecord.mBufferingStartOccurElapsedTimeMs;
        TPLogUtil.i(TAG, "Vod onBufferingEnd bufferingCostTimeMs:" + eventTimeSinceBootMs);
        if (eventTimeSinceBootMs <= 1200) {
            return;
        }
        TPVodReportParamRecord tPVodReportParamRecord = this.mReportParamRecord;
        tPVodReportParamRecord.mBufferingTotalCount++;
        tPVodReportParamRecord.mBufferingTotalDurationMs = (int) (tPVodReportParamRecord.mBufferingTotalDurationMs + eventTimeSinceBootMs);
        TPVodBufferingParams tPVodBufferingParams = new TPVodBufferingParams();
        tPVodBufferingParams.setPlaySpeed(this.mReportParamRecord.mPlaySpeed);
        tPVodBufferingParams.setCostTimeMs(eventTimeSinceBootMs);
        this.mReportUtils.updateCommonParams(this.mReportParamRecord.mCommonParams);
        TPCommonParams tPCommonParams = this.mReportParamRecord.mCommonParams;
        int i16 = this.mReportEventSeq;
        this.mReportEventSeq = i16 + 1;
        tPCommonParams.setSeq(i16);
        tPVodBufferingParams.copyCommonParams(this.mReportParamRecord.mCommonParams);
        Map<String, String> mapFillParamsToMap = tPVodBufferingParams.fillParamsToMap();
        dumpMapInfo("onBufferingEnd", mapFillParamsToMap);
        reportToExternalReportChannelIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_BUFFERING, mapFillParamsToMap);
        reportToBeaconIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_BUFFERING, mapFillParamsToMap);
    }

    private void onBufferingStart(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.BufferingStartEventInfo)) {
            TPLogUtil.e(TAG, "onBufferingStart fail:params is not match");
            return;
        }
        TPPlayerEventInfo.BufferingStartEventInfo bufferingStartEventInfo = (TPPlayerEventInfo.BufferingStartEventInfo) baseEventInfo;
        this.mIsBuffering = true;
        if (this.mIsSeeking) {
            return;
        }
        this.mReportParamRecord.mBufferingStartOccurElapsedTimeMs = bufferingStartEventInfo.getEventTimeSinceBootMs();
        TPLogUtil.i(TAG, "Vod onBufferingStart timeMs:" + this.mReportParamRecord.mBufferingStartOccurElapsedTimeMs);
    }

    private void onDTCdnUrlUpdate(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.DTCdnUrlUpdataEventInfo)) {
            TPLogUtil.e(TAG, "onDTCdnUrlUpdate fail:params is not match");
            return;
        }
        TPPlayerEventInfo.DTCdnUrlUpdataEventInfo dTCdnUrlUpdataEventInfo = (TPPlayerEventInfo.DTCdnUrlUpdataEventInfo) baseEventInfo;
        String cdnIp = dTCdnUrlUpdataEventInfo.getCdnIp();
        String userIp = dTCdnUrlUpdataEventInfo.getUserIp();
        TPLogUtil.i(TAG, "Vod onDTCdnUrlUpdate cdnIp:" + cdnIp + " uIp:" + userIp);
        TPVodReportParamRecord tPVodReportParamRecord = this.mReportParamRecord;
        tPVodReportParamRecord.mDTCdnIp = cdnIp;
        tPVodReportParamRecord.mDTUserIp = userIp;
    }

    private void onDTProcessUpdate(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.DTDownloadProgressUpdataEventInfo)) {
            TPLogUtil.e(TAG, "onDTProcessUpdate fail:params is not match");
            return;
        }
        int downloadSpeedKbps = ((TPPlayerEventInfo.DTDownloadProgressUpdataEventInfo) baseEventInfo).getDownloadSpeedKbps();
        TPLogUtil.i(TAG, "Vod onDTProcessUpdate speedKbps:" + downloadSpeedKbps);
        this.mReportParamRecord.mDTSpeedKbps = downloadSpeedKbps;
    }

    private void onDTProtocolUpdate(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.DTProtocalUpdateEventInfo)) {
            TPLogUtil.e(TAG, "onDTProtocolUpdate fail:params is not match");
            return;
        }
        String protocolVer = ((TPPlayerEventInfo.DTProtocalUpdateEventInfo) baseEventInfo).getProtocolVer();
        TPLogUtil.i(TAG, "Vod onDTProtocolUpdate protocolVer:" + protocolVer);
        this.mReportParamRecord.mDTProtocolVer = protocolVer;
    }

    private void onDrmInfo(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (baseEventInfo instanceof TPPlayerEventInfo.DrmEventInfo) {
            reportVodDrmInfoEvent(((TPPlayerEventInfo.DrmEventInfo) baseEventInfo).getDrmInfo());
        } else {
            TPLogUtil.e(TAG, "onDrmInfo fail:params is not match");
        }
    }

    private void onPlayerEnd(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (this.mIsPlayDone) {
            TPLogUtil.e(TAG, "Player has been called End");
            return;
        }
        this.mIsPlayDone = true;
        reportPlayerEndEvent(baseEventInfo.getEventTimeSinceBootMs(), 0, getGeneralPlayFlowParamsFromEventInfo(baseEventInfo), getDynamicStatisticParamsFromEventInfo(baseEventInfo));
        removeCachedReports(this.mReportParamRecord.mCommonParams.getFlowId());
    }

    private void onPlayerError(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (this.mIsPlayDone) {
            TPLogUtil.e(TAG, "Player has been called End");
            return;
        }
        this.mIsPlayDone = true;
        if (!(baseEventInfo instanceof TPPlayerEventInfo.PlayErrorEventInfo)) {
            TPLogUtil.e(TAG, "onPlayerError fail:params is not match");
            return;
        }
        TPPlayerEventInfo.PlayErrorEventInfo playErrorEventInfo = (TPPlayerEventInfo.PlayErrorEventInfo) baseEventInfo;
        reportPlayerEndEvent(playErrorEventInfo.getEventTimeSinceBootMs(), playErrorEventInfo.getErrorCode(), getGeneralPlayFlowParamsFromEventInfo(playErrorEventInfo), getDynamicStatisticParamsFromEventInfo(playErrorEventInfo));
        removeCachedReports(this.mReportParamRecord.mCommonParams.getFlowId());
    }

    private void onPlayerPause(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.PlayPauseEventInfo)) {
            TPLogUtil.e(TAG, "onPlayerPause fail:params is not match");
            return;
        }
        TPPlayerEventInfo.PlayPauseEventInfo playPauseEventInfo = (TPPlayerEventInfo.PlayPauseEventInfo) baseEventInfo;
        if (this.mIsPausing) {
            TPLogUtil.e(TAG, "onPlayerPause has been called");
            return;
        }
        this.mIsPausing = true;
        this.mReportParamRecord.mPauseStartOccurElapsedTimeMs = playPauseEventInfo.getEventTimeSinceBootMs();
        TPLogUtil.i(TAG, "Vod onPlayerPause timeMs:" + this.mReportParamRecord.mPauseStartOccurElapsedTimeMs);
    }

    private void onPlayerStart(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.PlayStartEventInfo)) {
            TPLogUtil.e(TAG, "onPlayerStart fail:params is not match");
            return;
        }
        TPPlayerEventInfo.PlayStartEventInfo playStartEventInfo = (TPPlayerEventInfo.PlayStartEventInfo) baseEventInfo;
        this.mIsPlayDone = false;
        this.mIsPausing = false;
        TPVodReportParamRecord tPVodReportParamRecord = this.mReportParamRecord;
        if (tPVodReportParamRecord.mPlayerFirstStartOccurElapsedTimeMs == 0) {
            tPVodReportParamRecord.mPlayerFirstStartOccurElapsedTimeMs = playStartEventInfo.getEventTimeSinceBootMs();
        }
        this.mReportParamRecord.mPlayerStartOccurElapsedTimeMs = playStartEventInfo.getEventTimeSinceBootMs();
        TPLogUtil.i(TAG, "Vod onPlayerStart timeMs:" + this.mReportParamRecord.mPlayerStartOccurElapsedTimeMs);
        TPVodReportParamRecord tPVodReportParamRecord2 = this.mReportParamRecord;
        if (tPVodReportParamRecord2.mPauseStartOccurElapsedTimeMs > 0) {
            long j16 = tPVodReportParamRecord2.mPauseTotalDurationMs;
            long eventTimeSinceBootMs = playStartEventInfo.getEventTimeSinceBootMs();
            TPVodReportParamRecord tPVodReportParamRecord3 = this.mReportParamRecord;
            tPVodReportParamRecord2.mPauseTotalDurationMs = j16 + (eventTimeSinceBootMs - tPVodReportParamRecord3.mPauseStartOccurElapsedTimeMs);
            tPVodReportParamRecord3.mPauseStartOccurElapsedTimeMs = 0L;
        }
    }

    private void onPrepareDone(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.PrepareEndEventInfo)) {
            TPLogUtil.e(TAG, "onPrepareDone fail:params is not match");
            return;
        }
        TPPlayerEventInfo.PrepareEndEventInfo prepareEndEventInfo = (TPPlayerEventInfo.PrepareEndEventInfo) baseEventInfo;
        long eventTimeSinceBootMs = prepareEndEventInfo.getEventTimeSinceBootMs() - this.mReporterInitParams.mTPPrepareStartOccurElapsedTimeMs;
        this.mReportParamRecord.mPrepareEndOccurElapsedTimeMs = prepareEndEventInfo.getEventTimeSinceBootMs();
        TPLogUtil.i(TAG, "Vod onPrepareDone timeMs:" + eventTimeSinceBootMs);
        fillStreamInfoToCommonParams(this.mReportParamRecord);
        TPCommonParams tPCommonParams = this.mReportParamRecord.mCommonParams;
        int i16 = this.mReportEventSeq;
        this.mReportEventSeq = i16 + 1;
        tPCommonParams.setSeq(i16);
        this.mReportUtils.updateCommonParams(this.mReportParamRecord.mCommonParams);
        fillInitExtReportInfoToCommonParams(this.mReportParamRecord);
        TPVodFirstLoadParams tPVodFirstLoadParams = new TPVodFirstLoadParams();
        tPVodFirstLoadParams.setCostTimeMs(eventTimeSinceBootMs);
        tPVodFirstLoadParams.copyCommonParams(this.mReportParamRecord.mCommonParams);
        Map<String, String> mapFillParamsToMap = tPVodFirstLoadParams.fillParamsToMap();
        dumpMapInfo("onPrepareDone", mapFillParamsToMap);
        reportToExternalReportChannelIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_FIRST_LOAD, mapFillParamsToMap);
        reportToBeaconIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_FIRST_LOAD, mapFillParamsToMap);
    }

    private void onSeekEnd(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.SeekEndEventInfo)) {
            TPLogUtil.e(TAG, "onSeekEnd fail:params is not match");
            return;
        }
        this.mIsSeeking = false;
        long eventTimeSinceBootMs = ((TPPlayerEventInfo.SeekEndEventInfo) baseEventInfo).getEventTimeSinceBootMs();
        TPVodReportParamRecord tPVodReportParamRecord = this.mReportParamRecord;
        long j16 = eventTimeSinceBootMs - tPVodReportParamRecord.mSeekStartOccurElapsedTimeMs;
        if (j16 > 1200) {
            tPVodReportParamRecord.mSeekBufferingTotalCount++;
            tPVodReportParamRecord.mSeekBufferingTotalDurationMs = (int) (tPVodReportParamRecord.mSeekBufferingTotalDurationMs + j16);
        }
        tPVodReportParamRecord.mSeekTotalCount++;
        TPLogUtil.i(TAG, "Vod onSeekEnd seekCostTimeMs:" + j16 + " mSeekTotalCount:" + this.mReportParamRecord.mSeekTotalCount + " mSeekBufferingTotalCount:" + this.mReportParamRecord.mSeekBufferingTotalCount + " mSeekBufferingTotalDurationMs:" + this.mReportParamRecord.mSeekBufferingTotalDurationMs);
    }

    private void onSeekStart(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.SeekStartEventInfo)) {
            TPLogUtil.e(TAG, "onSeekStart fail:params is not match");
            return;
        }
        TPPlayerEventInfo.SeekStartEventInfo seekStartEventInfo = (TPPlayerEventInfo.SeekStartEventInfo) baseEventInfo;
        if (this.mIsBuffering) {
            onBufferingEnd(new TPPlayerEventInfo.BufferingEndEventInfo());
        }
        if (this.mIsSeeking) {
            onSeekEnd(new TPPlayerEventInfo.SeekEndEventInfo());
        }
        this.mIsSeeking = true;
        this.mReportParamRecord.mSeekStartOccurElapsedTimeMs = seekStartEventInfo.getEventTimeSinceBootMs();
        TPLogUtil.i(TAG, "Vod onSeekStart timeMs:" + this.mReportParamRecord.mSeekStartOccurElapsedTimeMs);
    }

    private void onSelectTrackEnd(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.SelectTrackEndEventInfo)) {
            TPLogUtil.e(TAG, "onSelectTrackEnd fail:params is not match");
            return;
        }
        TPPlayerEventInfo.SelectTrackEndEventInfo selectTrackEndEventInfo = (TPPlayerEventInfo.SelectTrackEndEventInfo) baseEventInfo;
        int errorCode = selectTrackEndEventInfo.getErrorCode();
        long opaque = selectTrackEndEventInfo.getOpaque();
        TPLogUtil.i(TAG, "Vod onSelectTrackEnd errorCode:" + errorCode + " trackUniqueIndex:" + opaque);
        reportSelectTrackEndEvent(opaque, selectTrackEndEventInfo.getEventTimeSinceBootMs(), errorCode);
    }

    private void onSelectTrackStart(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.SelectTrackStartEventInfo)) {
            TPLogUtil.e(TAG, "onSelectTrackStart fail:params is not match");
            return;
        }
        TPPlayerEventInfo.SelectTrackStartEventInfo selectTrackStartEventInfo = (TPPlayerEventInfo.SelectTrackStartEventInfo) baseEventInfo;
        int trackIndex = selectTrackStartEventInfo.getTrackIndex();
        long opaque = selectTrackStartEventInfo.getOpaque();
        TPLogUtil.i(TAG, "Vod onSelectTrackStart trackId:" + trackIndex + " trackUniqueIndex:" + opaque);
        if (this.mReportParamRecord.mSelectTrackInfoList.containsKey(Long.valueOf(opaque))) {
            return;
        }
        TPVodReportParamRecord.TPSelectTrackInfo tPSelectTrackInfo = new TPVodReportParamRecord.TPSelectTrackInfo();
        tPSelectTrackInfo.mSelectTrackId = trackIndex;
        tPSelectTrackInfo.mTrackInfo = selectTrackStartEventInfo.getTrackInfo();
        tPSelectTrackInfo.mSelectTrackStartOccurElapsedTimeMs = selectTrackStartEventInfo.getEventTimeSinceBootMs();
        this.mReportParamRecord.mSelectTrackInfoList.put(Long.valueOf(selectTrackStartEventInfo.getOpaque()), tPSelectTrackInfo);
    }

    private void onSetPlaySpeed(TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (!(baseEventInfo instanceof TPPlayerEventInfo.SetPlaySpeedEventInfo)) {
            TPLogUtil.e(TAG, "onSetPlaySpeed fail:params is not match");
            return;
        }
        this.mReportParamRecord.mPlaySpeed = ((TPPlayerEventInfo.SetPlaySpeedEventInfo) baseEventInfo).getPlaySpeedRatio();
        TPLogUtil.i(TAG, "Vod onSetPlaySpeed mPlaySpeed:" + this.mReportParamRecord.mPlaySpeed);
    }

    private void reportPlayerEndEvent(long j16, int i16, TPGeneralPlayFlowParams tPGeneralPlayFlowParams, TPDynamicStatisticParams tPDynamicStatisticParams) {
        if (this.mIsBuffering) {
            onBufferingEnd(new TPPlayerEventInfo.BufferingEndEventInfo());
            this.mIsBuffering = false;
        }
        if (this.mIsSeeking) {
            onSeekEnd(new TPPlayerEventInfo.SeekEndEventInfo());
            this.mIsSeeking = false;
        }
        if (this.mIsPausing) {
            TPVodReportParamRecord tPVodReportParamRecord = this.mReportParamRecord;
            if (tPVodReportParamRecord.mPauseStartOccurElapsedTimeMs > 0) {
                long j17 = tPVodReportParamRecord.mPauseTotalDurationMs;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                TPVodReportParamRecord tPVodReportParamRecord2 = this.mReportParamRecord;
                tPVodReportParamRecord.mPauseTotalDurationMs = j17 + (jElapsedRealtime - tPVodReportParamRecord2.mPauseStartOccurElapsedTimeMs);
                tPVodReportParamRecord2.mPauseStartOccurElapsedTimeMs = 0L;
            }
            this.mIsPausing = false;
        }
        TPLogUtil.i(TAG, "reportPlayerEndEvent playerStopTimeMs:" + j16 + " errorCode:" + i16);
        reportVodEndFlowEvent(tPGeneralPlayFlowParams, tPDynamicStatisticParams);
        reportVodEndEvent(j16, i16, tPGeneralPlayFlowParams);
    }

    private void reportSelectTrackEndEvent(long j16, long j17, int i16) {
        if (!this.mReportParamRecord.mSelectTrackInfoList.containsKey(Long.valueOf(j16))) {
            TPLogUtil.e(TAG, "reportSelectTrackEndEvent mSelectTrackInfoList is not contain key:" + j16);
            return;
        }
        TPVodReportParamRecord.TPSelectTrackInfo tPSelectTrackInfo = this.mReportParamRecord.mSelectTrackInfoList.get(Long.valueOf(j16));
        long j18 = j17 - tPSelectTrackInfo.mSelectTrackStartOccurElapsedTimeMs;
        TPLogUtil.i(TAG, "reportSelectTrackEndEvent trackUniqueIndex:" + j16 + " costTimeMs:" + j18 + " trackId:" + tPSelectTrackInfo.mSelectTrackId);
        TPVodSelectTrackParams tPVodSelectTrackParams = new TPVodSelectTrackParams();
        tPVodSelectTrackParams.setErrorCode(i16);
        tPVodSelectTrackParams.setCostTimeMs(j18);
        tPVodSelectTrackParams.setMediaType(tPSelectTrackInfo.mTrackInfo.getTrackType());
        tPVodSelectTrackParams.setAttachFormat(tPSelectTrackInfo.mTrackInfo.isInternal ? 1 : 0);
        this.mReportUtils.updateCommonParams(this.mReportParamRecord.mCommonParams);
        TPCommonParams tPCommonParams = this.mReportParamRecord.mCommonParams;
        int i17 = this.mReportEventSeq;
        this.mReportEventSeq = i17 + 1;
        tPCommonParams.setSeq(i17);
        tPVodSelectTrackParams.copyCommonParams(this.mReportParamRecord.mCommonParams);
        Map<String, String> mapFillParamsToMap = tPVodSelectTrackParams.fillParamsToMap();
        dumpMapInfo("onSelectTrackEnd", mapFillParamsToMap);
        reportToExternalReportChannelIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_SELECT_TRACK, mapFillParamsToMap);
        reportToBeaconIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_SELECT_TRACK, mapFillParamsToMap);
        this.mReportParamRecord.mSelectTrackInfoList.remove(Long.valueOf(j16));
    }

    private void reportVodDrmInfoEvent(TPDrmInfo tPDrmInfo) {
        Map<String, String> mapFillParamsToMap = getVodDrmParams(tPDrmInfo).fillParamsToMap();
        dumpMapInfo("reportPlayerDrmInfoEvent", mapFillParamsToMap);
        reportToExternalReportChannelIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_DRM, mapFillParamsToMap);
        reportToBeaconIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_DRM, mapFillParamsToMap);
    }

    private void reportVodEndEvent(long j16, int i16, TPGeneralPlayFlowParams tPGeneralPlayFlowParams) {
        Map<String, String> mapFillParamsToMap = getVodEndParams(j16, i16, tPGeneralPlayFlowParams).fillParamsToMap();
        dumpMapInfo("reportVodEndEvent", mapFillParamsToMap);
        reportToExternalReportChannelIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_END, mapFillParamsToMap);
        reportToBeaconIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_END, mapFillParamsToMap);
    }

    private void reportVodEndFlowEvent(TPGeneralPlayFlowParams tPGeneralPlayFlowParams, TPDynamicStatisticParams tPDynamicStatisticParams) {
        Map<String, String> mapFillParamsToMap = getVodPlayFlowParams(tPGeneralPlayFlowParams, tPDynamicStatisticParams).fillParamsToMap();
        dumpMapInfo("reportVodEndFlowEvent", mapFillParamsToMap);
        reportToExternalReportChannelIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_FLOW, mapFillParamsToMap);
        reportToBeaconIfNeed(TPReportEventId.TP_REPORT_EVENT_VOD_FLOW, mapFillParamsToMap);
    }

    @Override // com.tencent.thumbplayer.tplayer.reportv2.TPBaseReporter, com.tencent.thumbplayer.tplayer.reportv2.ITPReporter
    public void init(Context context, TPReporterInitParams tPReporterInitParams) {
        super.init(context, tPReporterInitParams);
        this.mReportUtils.initDeviceParams(this.mReportParamRecord.mCommonParams);
    }

    @Override // com.tencent.thumbplayer.tplayer.reportv2.TPBaseReporter, com.tencent.thumbplayer.tplayer.reportv2.ITPReporter
    public void onEvent(int i16, TPPlayerEventInfo.BaseEventInfo baseEventInfo) {
        if (i16 == 1001) {
            onAppForeground();
        }
        if (i16 == 1002) {
            onAppBackground();
            return;
        }
        switch (i16) {
            case 2:
                onPrepareDone(baseEventInfo);
                break;
            case 3:
                onPlayerStart(baseEventInfo);
                break;
            case 4:
                onPlayerPause(baseEventInfo);
                break;
            case 5:
                onPlayerEnd(baseEventInfo);
                break;
            case 6:
                onPlayerError(baseEventInfo);
                break;
            case 7:
                onSeekStart(baseEventInfo);
                break;
            case 8:
                onSeekEnd(baseEventInfo);
                break;
            case 9:
                onBufferingStart(baseEventInfo);
                break;
            case 10:
                onBufferingEnd(baseEventInfo);
                break;
            case 11:
                onSelectTrackStart(baseEventInfo);
                break;
            case 12:
                onSelectTrackEnd(baseEventInfo);
                break;
            case 13:
                onSetPlaySpeed(baseEventInfo);
                break;
            case 14:
                onDrmInfo(baseEventInfo);
                break;
            default:
                switch (i16) {
                    case 100:
                        onDTProcessUpdate(baseEventInfo);
                        break;
                    case 101:
                        onDTCdnUrlUpdate(baseEventInfo);
                        break;
                    case 102:
                        onDTProtocolUpdate(baseEventInfo);
                        break;
                }
        }
    }

    @Override // com.tencent.thumbplayer.tplayer.reportv2.TPBaseReporter, com.tencent.thumbplayer.tplayer.reportv2.ITPReporter
    public void reset() {
        super.reset();
    }
}
