package com.tencent.maas.utils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class MJVideoClassifierResult {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f30008a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f30009b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f30010c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f30011d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f30012e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f30013f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f30014g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f30015h;

    public MJVideoClassifierResult(int[] iArr, int[] iArr2, float[] fArr, int[] iArr3, float[] fArr2, float[] fArr3, int[] iArr4, int[] iArr5, float[] fArr4) {
        this.f30008a = iArr;
        this.f30009b = iArr2;
        this.f30010c = fArr;
        this.f30011d = iArr3;
        this.f30012e = fArr2;
        this.f30013f = fArr3;
        this.f30014g = new HashMap(iArr4.length);
        for (int i16 = 0; i16 < iArr4.length; i16++) {
            this.f30014g.put(Integer.valueOf(iArr4[i16]), Integer.valueOf(iArr5[i16]));
        }
        this.f30015h = fArr4;
    }

    public String toString() {
        return "MJVideoClassifierResult{VisionTaskOutLabels=" + Arrays.toString(this.f30008a) + ", VisionTaskExceedsThreshold=" + Arrays.toString(this.f30009b) + ", VisionTaskOutScores=" + Arrays.toString(this.f30010c) + ", AudioTaskOutLabels=" + Arrays.toString(this.f30011d) + ", AudioTaskOutScores=" + Arrays.toString(this.f30012e) + ", LastVersionOutScores=" + Arrays.toString(this.f30013f) + ", Clusters=" + this.f30014g.toString() + ", EmbeddingFeature=" + Arrays.toString(this.f30015h) + '}';
    }
}
