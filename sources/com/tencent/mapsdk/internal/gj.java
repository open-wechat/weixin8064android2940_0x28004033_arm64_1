package com.tencent.mapsdk.internal;

import android.opengl.Matrix;

/* loaded from: classes11.dex */
public final class gj {

    /* renamed from: a, reason: collision with root package name */
    public float f31025a;

    /* renamed from: b, reason: collision with root package name */
    public float f31026b;

    /* renamed from: c, reason: collision with root package name */
    public float f31027c;

    /* renamed from: d, reason: collision with root package name */
    public float f31028d = 1.0f;

    public gj() {
    }

    private gj a(float[] fArr) {
        float[] fArr2 = new float[4];
        Matrix.multiplyMV(fArr2, 0, fArr, 0, new float[]{this.f31025a, this.f31026b, this.f31027c, this.f31028d}, 0);
        float f16 = fArr2[0];
        float f17 = fArr2[3];
        return new gj(f16 / f17, fArr2[1] / f17, fArr2[2] / f17);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gj)) {
            return false;
        }
        gj gjVar = (gj) obj;
        return this.f31025a == gjVar.f31025a && this.f31026b == gjVar.f31026b && this.f31027c == gjVar.f31027c;
    }

    public final String toString() {
        return this.f31025a + "," + this.f31026b + "," + this.f31027c;
    }

    public gj(float f16, float f17, float f18) {
        this.f31025a = f16;
        this.f31026b = f17;
        this.f31027c = f18;
    }
}
