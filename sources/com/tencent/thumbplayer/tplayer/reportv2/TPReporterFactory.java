package com.tencent.thumbplayer.tplayer.reportv2;

import com.tencent.thumbplayer.utils.TPLogUtil;

/* loaded from: classes14.dex */
public class TPReporterFactory {
    private static final String TAG = "TPReporterFactory";

    public static ITPReporter createReporterWithType(int i16) {
        if (i16 == 0) {
            return new TPVodReporter();
        }
        if (i16 == 1) {
            return new TPLiveReporter();
        }
        if (i16 == 2) {
            return new TPPrepareFailReporter();
        }
        TPLogUtil.e(TAG, "Type is not match ReporterType, return null");
        return null;
    }
}
