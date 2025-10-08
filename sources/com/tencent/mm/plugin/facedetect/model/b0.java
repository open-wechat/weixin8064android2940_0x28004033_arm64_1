package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class b0 {

    /* renamed from: d, reason: collision with root package name */
    public static b0 f94457d;

    /* renamed from: a, reason: collision with root package name */
    public int f94458a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int[] f94459b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f94460c = -1;

    public a0 a() {
        String strEngineGetCurrMotionData;
        y yVar = y.INSTANCE;
        int iH = yVar.h();
        FaceProNative faceProNative = yVar.f94508d.f94510i.f94509a;
        if (faceProNative == null) {
            strEngineGetCurrMotionData = null;
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: get motion data not init", null);
        } else {
            strEngineGetCurrMotionData = faceProNative.engineGetCurrMotionData();
        }
        return new a0(iH, strEngineGetCurrMotionData);
    }

    public String toString() {
        return "FaceDetectProcessModel{mProcessInSequence=" + Arrays.toString(this.f94459b) + '}';
    }
}
