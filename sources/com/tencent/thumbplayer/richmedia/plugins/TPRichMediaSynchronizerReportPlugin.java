package com.tencent.thumbplayer.richmedia.plugins;

import android.os.SystemClock;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaFeature;
import com.tencent.thumbplayer.common.report.ITPReportProperties;
import com.tencent.thumbplayer.common.report.TPBeaconReportWrapper;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase;
import com.tencent.thumbplayer.utils.TPNetworkChangeMonitor;
import com.tencent.thumbplayer.utils.TPProperties;
import com.tencent.thumbplayer.utils.TPReadWriteLock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes14.dex */
public class TPRichMediaSynchronizerReportPlugin implements ITPPluginBase {
    private static final String REPORT_EVENT_RICH_MEDIA_FEATURE_DATA_CALLBACK = "rich_media_feature_data_callback";
    private static final String REPORT_EVENT_RICH_MEDIA_FEATURE_SELECT = "rich_media_feature_select";
    private static final String REPORT_EVENT_RICH_MEDIA_PREPARE = "rich_media_prepare";
    private static final String REPORT_KEY_APP_PLATFORM = "appplatform";
    private static final String REPORT_KEY_CODE = "code";
    private static final String REPORT_KEY_DURATION = "duration";
    private static final String REPORT_KEY_FEATURE_TYPE = "featuretype";
    private static final String REPORT_KEY_FLOW_ID = "flowid";
    private static final String REPORT_KEY_GUID = "guid";
    private static final String REPORT_KEY_NETWORK = "network";
    private static final String REPORT_KEY_POSITION = "position";
    private static final String REPORT_KEY_SEQ = "seq";
    private static final String REPORT_KEY_URL = "url";
    private static final int SUCCESS = 0;
    private TPRichMediaFeature[] mFeatures;
    private String mFlowId;
    private String mUrl;
    TPReadWriteLock mLock = new TPReadWriteLock();
    private int mSelectSeq = 0;
    private int mCallbackDataSeq = 0;
    private int mCurrentPositionMs = -1;
    private long mPrepareStartTimeMs = 0;
    private List<TPSelectFeatureParam> mSelectFeatureParams = new ArrayList();
    private Map<Integer, TPCallbackDataParam> mCallbackDataParams = new HashMap();

    public static class TPCallbackDataParam {
        public int seq;
        public long startTimeMs;

        private TPCallbackDataParam() {
        }
    }

    public static class TPSelectFeatureParam {
        public int featureIndex;
        public int seq;
        public long startTimeMs;

        private TPSelectFeatureParam() {
        }
    }

    private void addCommonProperties(ITPReportProperties iTPReportProperties) {
        iTPReportProperties.put("url", this.mUrl);
        iTPReportProperties.put("flowid", this.mFlowId);
        iTPReportProperties.put("guid", TPPlayerConfig.getGuid());
        iTPReportProperties.put(REPORT_KEY_APP_PLATFORM, TPPlayerConfig.getPlatform());
        iTPReportProperties.put("network", TPNetworkChangeMonitor.getDetailNetSubType());
    }

    private void allFeatureDataCallbackDone(int i16) {
        if (this.mFeatures != null) {
            for (int i17 = 0; i17 < this.mFeatures.length; i17++) {
                featureDataCallbackDone(i17, 0);
            }
        }
    }

    private void allFeatureSelectDone(int i16) {
        if (this.mFeatures != null) {
            for (int i17 = 0; i17 < this.mFeatures.length; i17++) {
                featureSelectDone(i17, 0);
            }
        }
    }

    private void clearResource() {
        this.mFeatures = null;
        this.mSelectSeq = 0;
        this.mCallbackDataSeq = 0;
        this.mPrepareStartTimeMs = 0L;
        this.mSelectFeatureParams.clear();
        this.mCallbackDataParams.clear();
    }

    private void featureDataCallbackDone(int i16, int i17) {
        if (this.mCallbackDataParams.containsKey(Integer.valueOf(i16))) {
            reportFeatureDataCallback(this.mCallbackDataParams.get(Integer.valueOf(i16)), getFeatureType(i16), i17);
            this.mCallbackDataParams.remove(Integer.valueOf(i16));
        }
    }

    private void featureSelectDone(int i16, int i17) {
        String featureType = getFeatureType(i16);
        Iterator<TPSelectFeatureParam> it = this.mSelectFeatureParams.iterator();
        while (it.hasNext()) {
            TPSelectFeatureParam next = it.next();
            if (next.featureIndex == i16) {
                reportFeatureSelect(next, featureType, i17);
                it.remove();
            }
        }
    }

    private void finishReport(int i16) {
        reportRichMediaPrepared(i16);
        allFeatureSelectDone(i16);
        allFeatureDataCallbackDone(i16);
    }

    private void finishReportAndClearResource(int i16) {
        finishReport(i16);
        clearResource();
    }

    private String getFeatureType(int i16) {
        TPRichMediaFeature[] tPRichMediaFeatureArr = this.mFeatures;
        return (tPRichMediaFeatureArr == null || i16 < 0 || i16 >= tPRichMediaFeatureArr.length) ? "" : tPRichMediaFeatureArr[i16].getFeatureType();
    }

    private void onDeselectDone(int i16) {
        featureDataCallbackDone(i16, 0);
    }

    private void onError(int i16) {
        finishReportAndClearResource(i16);
    }

    private void onFeatureFailure(int i16, int i17) {
        featureSelectDone(i16, i17);
        featureDataCallbackDone(i16, i17);
    }

    private void onPrepared(Object obj) {
        if (obj instanceof TPRichMediaFeature[]) {
            this.mFeatures = (TPRichMediaFeature[]) obj;
        }
        reportRichMediaPrepared(0);
    }

    private void onRelease() {
        finishReportAndClearResource(0);
    }

    private void onReset() {
        finishReportAndClearResource(0);
    }

    private void onSelectDone(int i16) {
        featureSelectDone(i16, 0);
        if (this.mCallbackDataParams.containsKey(Integer.valueOf(i16))) {
            return;
        }
        this.mCallbackDataSeq++;
        TPCallbackDataParam tPCallbackDataParam = new TPCallbackDataParam();
        tPCallbackDataParam.seq = this.mCallbackDataSeq;
        tPCallbackDataParam.startTimeMs = SystemClock.elapsedRealtime();
        this.mCallbackDataParams.put(Integer.valueOf(i16), tPCallbackDataParam);
    }

    private void onSetUrl(String str) {
        this.mFlowId = UUID.randomUUID().toString() + System.nanoTime() + "_" + TPPlayerConfig.getPlatform();
        this.mUrl = str;
    }

    private void onStartDeselect(int i16) {
        featureSelectDone(i16, 0);
    }

    private void onStartPrepare() {
        this.mPrepareStartTimeMs = SystemClock.elapsedRealtime();
    }

    private void onStartSelect(int i16) {
        this.mSelectSeq++;
        TPSelectFeatureParam tPSelectFeatureParam = new TPSelectFeatureParam();
        tPSelectFeatureParam.featureIndex = i16;
        tPSelectFeatureParam.seq = this.mSelectSeq;
        tPSelectFeatureParam.startTimeMs = SystemClock.elapsedRealtime();
        this.mSelectFeatureParams.add(tPSelectFeatureParam);
    }

    private void onUpdatePosition(int i16) {
        this.mCurrentPositionMs = i16;
    }

    private void reportEvent(String str, ITPReportProperties iTPReportProperties) {
        addCommonProperties(iTPReportProperties);
        TPBeaconReportWrapper.trackCustomKVEvent(str, iTPReportProperties);
    }

    private void reportFeatureDataCallback(TPCallbackDataParam tPCallbackDataParam, String str, int i16) {
        TPProperties tPProperties = new TPProperties();
        tPProperties.put("duration", SystemClock.elapsedRealtime() - tPCallbackDataParam.startTimeMs);
        tPProperties.put("code", i16);
        tPProperties.put("seq", tPCallbackDataParam.seq);
        tPProperties.put(REPORT_KEY_FEATURE_TYPE, str);
        tPProperties.put(REPORT_KEY_POSITION, this.mCurrentPositionMs);
        reportEvent(REPORT_EVENT_RICH_MEDIA_FEATURE_DATA_CALLBACK, tPProperties);
    }

    private void reportFeatureSelect(TPSelectFeatureParam tPSelectFeatureParam, String str, int i16) {
        TPProperties tPProperties = new TPProperties();
        tPProperties.put("duration", SystemClock.elapsedRealtime() - tPSelectFeatureParam.startTimeMs);
        tPProperties.put("code", i16);
        tPProperties.put("seq", tPSelectFeatureParam.seq);
        tPProperties.put(REPORT_KEY_FEATURE_TYPE, str);
        tPProperties.put(REPORT_KEY_POSITION, this.mCurrentPositionMs);
        reportEvent(REPORT_EVENT_RICH_MEDIA_FEATURE_SELECT, tPProperties);
    }

    private void reportRichMediaPrepared(int i16) {
        if (this.mPrepareStartTimeMs <= 0) {
            return;
        }
        TPProperties tPProperties = new TPProperties();
        tPProperties.put("duration", SystemClock.elapsedRealtime() - this.mPrepareStartTimeMs);
        tPProperties.put("code", i16);
        reportEvent(REPORT_EVENT_RICH_MEDIA_PREPARE, tPProperties);
        this.mPrepareStartTimeMs = 0L;
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onAttach() {
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onDetach() {
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onEvent(int i16, int i17, int i18, String str, Object obj) {
        this.mLock.writeLock().lock();
        switch (i16) {
            case 300:
                onStartPrepare();
                break;
            case 301:
                onPrepared(obj);
                break;
            case 302:
                onStartSelect(i17);
                break;
            case 303:
                onSelectDone(i17);
                break;
            case 304:
                onStartDeselect(i17);
                break;
            case 305:
                onDeselectDone(i17);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                onReset();
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                onRelease();
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                onError(i17);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                onSetUrl(str);
                break;
            case 310:
                onFeatureFailure(i17, i18);
                break;
            case 311:
                onUpdatePosition(i17);
                break;
        }
        this.mLock.writeLock().unlock();
    }
}
