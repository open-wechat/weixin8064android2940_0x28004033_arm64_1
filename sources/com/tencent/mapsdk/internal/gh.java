package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class gh {

    /* renamed from: a, reason: collision with root package name */
    public gj f31018a;

    /* renamed from: b, reason: collision with root package name */
    public gj f31019b;

    /* renamed from: c, reason: collision with root package name */
    public gj f31020c;

    /* renamed from: d, reason: collision with root package name */
    private gk f31021d;

    public gh() {
        this.f31021d = new gk();
    }

    private void a(gj gjVar, gj gjVar2, gj gjVar3) {
        this.f31018a = gjVar;
        this.f31019b = gjVar2;
        this.f31020c = gjVar3;
        this.f31021d.a(gjVar);
        this.f31021d.a(gjVar2);
        this.f31021d.a(gjVar3);
    }

    private float[] b() {
        return this.f31021d.a();
    }

    public gh(gj gjVar, gj gjVar2, gj gjVar3) {
        this();
        a(gjVar, gjVar2, gjVar3);
    }

    public gh(float[] fArr) {
        this();
        a(new gj(fArr[0], fArr[1], fArr[2]), new gj(fArr[3], fArr[4], fArr[5]), new gj(fArr[6], fArr[7], fArr[8]));
    }

    private boolean a(float[] fArr) {
        gj gjVar = new gj(fArr[0], fArr[1], fArr[2]);
        return ((double) Math.abs(a() - ((new gh(gjVar, this.f31018a, this.f31019b).a() + new gh(gjVar, this.f31018a, this.f31020c).a()) + new gh(gjVar, this.f31019b, this.f31020c).a()))) < 0.001d;
    }

    public final float a() {
        float[] fArrA = this.f31021d.a();
        float fA = a(fArrA[0], fArrA[1], fArrA[2], fArrA[3], fArrA[4], fArrA[5]);
        float fA2 = a(fArrA[3], fArrA[4], fArrA[5], fArrA[6], fArrA[7], fArrA[8]);
        float fA3 = ((fA + fA2) + a(fArrA[0], fArrA[1], fArrA[2], fArrA[6], fArrA[7], fArrA[8])) / 2.0f;
        return (float) Math.sqrt((fA3 - fA) * fA3 * (fA3 - fA2) * (fA3 - r1));
    }

    private static float a(float f16, float f17, float f18, float f19, float f26, float f27) {
        float f28 = f16 - f19;
        float f29 = f17 - f26;
        float f36 = f18 - f27;
        return (float) Math.sqrt((f28 * f28) + (f29 * f29) + (f36 * f36));
    }
}
