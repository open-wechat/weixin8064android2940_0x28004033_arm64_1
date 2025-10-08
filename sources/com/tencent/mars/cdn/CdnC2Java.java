package com.tencent.mars.cdn;

import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;

/* loaded from: classes10.dex */
public class CdnC2Java {
    private static final String TAG = "mars.CdnC2Java";

    public static String calcVideoRangeTs(String str, double d16, long j16) {
        return ((ISightJNIService) n0.c(ISightJNIService.class)).calcVideoRangeTs(str, d16, j16);
    }
}
