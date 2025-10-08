package com.tencent.thumbplayer.richmedia.async;

import android.content.Context;
import com.tencent.thumbplayer.api.TPTimeRange;
import com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester;
import com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequesterListener;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaFeature;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaFeatureData;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaFeature;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaFeatureData;
import com.tencent.thumbplayer.core.richmedia.TPNativeTimeRange;
import com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester;
import com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequesterListener;
import com.tencent.thumbplayer.core.richmedia.async.TPNativeRichMediaAsyncRequester;
import com.tencent.thumbplayer.utils.TPLogUtil;

/* loaded from: classes15.dex */
public class TPRichMediaAsyncRequester implements ITPRichMediaAsyncRequester {
    private static final int INVALID_REQUEST_ID = -1;
    private static final String TAG = "TPRichMediaAsyncRequester";
    private final ITPNativeRichMediaAsyncRequester mNativeRichMediaAsyncRequester;

    public class TPNativeRequestListener implements ITPNativeRichMediaAsyncRequesterListener {
        private final ITPRichMediaAsyncRequesterListener mRichMediaAsyncRequesterListener;

        public TPNativeRequestListener(ITPRichMediaAsyncRequesterListener iTPRichMediaAsyncRequesterListener) {
            this.mRichMediaAsyncRequesterListener = iTPRichMediaAsyncRequesterListener;
        }

        @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequesterListener
        public void onFeatureDataRequestFailure(ITPNativeRichMediaAsyncRequester iTPNativeRichMediaAsyncRequester, int i16, int i17, int i18) {
            this.mRichMediaAsyncRequesterListener.onFeatureDataRequestFailure(TPRichMediaAsyncRequester.this, i16, i17, i18);
        }

        @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequesterListener
        public void onFeatureDataRequestSuccess(ITPNativeRichMediaAsyncRequester iTPNativeRichMediaAsyncRequester, int i16, int i17, TPNativeRichMediaFeatureData tPNativeRichMediaFeatureData) {
            this.mRichMediaAsyncRequesterListener.onFeatureDataRequestSuccess(TPRichMediaAsyncRequester.this, i16, i17, new TPRichMediaFeatureData(tPNativeRichMediaFeatureData));
        }

        @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequesterListener
        public void onRequesterError(ITPNativeRichMediaAsyncRequester iTPNativeRichMediaAsyncRequester, int i16) {
            this.mRichMediaAsyncRequesterListener.onRequesterError(TPRichMediaAsyncRequester.this, i16);
        }

        @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequesterListener
        public void onRequesterPrepared(ITPNativeRichMediaAsyncRequester iTPNativeRichMediaAsyncRequester) {
            this.mRichMediaAsyncRequesterListener.onRequesterPrepared(TPRichMediaAsyncRequester.this);
        }
    }

    public TPRichMediaAsyncRequester(Context context) {
        this.mNativeRichMediaAsyncRequester = new TPNativeRichMediaAsyncRequester(context);
    }

    private TPNativeTimeRange[] toNativeTimeRanges(TPTimeRange[] tPTimeRangeArr) {
        if (tPTimeRangeArr == null || tPTimeRangeArr.length == 0) {
            return new TPNativeTimeRange[0];
        }
        TPNativeTimeRange[] tPNativeTimeRangeArr = new TPNativeTimeRange[tPTimeRangeArr.length];
        for (int i16 = 0; i16 < tPTimeRangeArr.length; i16++) {
            TPTimeRange tPTimeRange = tPTimeRangeArr[i16];
            if (tPTimeRange == null) {
                return new TPNativeTimeRange[0];
            }
            tPNativeTimeRangeArr[i16] = new TPNativeTimeRange(tPTimeRange.getStartTimeMs(), tPTimeRange.getEndTimeMs());
        }
        return tPNativeTimeRangeArr;
    }

    private TPRichMediaFeature[] toTPFeatureArray(TPNativeRichMediaFeature[] tPNativeRichMediaFeatureArr) {
        if (tPNativeRichMediaFeatureArr == null || tPNativeRichMediaFeatureArr.length == 0) {
            return new TPRichMediaFeature[0];
        }
        TPRichMediaFeature[] tPRichMediaFeatureArr = new TPRichMediaFeature[tPNativeRichMediaFeatureArr.length];
        for (int i16 = 0; i16 < tPNativeRichMediaFeatureArr.length; i16++) {
            tPRichMediaFeatureArr[i16] = new TPRichMediaFeature(tPNativeRichMediaFeatureArr[i16]);
        }
        return tPRichMediaFeatureArr;
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public void cancelRequest(int i16) {
        this.mNativeRichMediaAsyncRequester.cancelRequest(i16);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public TPRichMediaFeature[] getFeatures() {
        return toTPFeatureArray(this.mNativeRichMediaAsyncRequester.getFeatures());
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public void prepareAsync() {
        this.mNativeRichMediaAsyncRequester.prepareAsync();
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public void release() {
        this.mNativeRichMediaAsyncRequester.release();
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeMs(int i16, long j16) {
        return this.mNativeRichMediaAsyncRequester.requestFeatureDataAsyncAtTimeMs(i16, j16);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeMsArray(int i16, long[] jArr) {
        return this.mNativeRichMediaAsyncRequester.requestFeatureDataAsyncAtTimeMsArray(i16, jArr);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeRange(int i16, TPTimeRange tPTimeRange) {
        if (tPTimeRange != null) {
            return this.mNativeRichMediaAsyncRequester.requestFeatureDataAsyncAtTimeRange(i16, new TPNativeTimeRange(tPTimeRange.getStartTimeMs(), tPTimeRange.getEndTimeMs()));
        }
        TPLogUtil.w(TAG, "requestFeatureDataAsyncAtTimeRange, timeRange == null");
        return -1;
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeRanges(int i16, TPTimeRange[] tPTimeRangeArr) {
        TPNativeTimeRange[] nativeTimeRanges = toNativeTimeRanges(tPTimeRangeArr);
        if (nativeTimeRanges.length != 0) {
            return this.mNativeRichMediaAsyncRequester.requestFeatureDataAsyncAtTimeRanges(i16, nativeTimeRanges);
        }
        TPLogUtil.w(TAG, "requestFeatureDataAsyncAtTimeRanges, toNativeTimeRanges return empty array");
        return -1;
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public void setRequesterListener(ITPRichMediaAsyncRequesterListener iTPRichMediaAsyncRequesterListener) {
        this.mNativeRichMediaAsyncRequester.setRequesterListener(new TPNativeRequestListener(iTPRichMediaAsyncRequesterListener));
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaAsyncRequester
    public void setRichMediaSource(String str) {
        this.mNativeRichMediaAsyncRequester.setRichMediaSource(str);
    }
}
