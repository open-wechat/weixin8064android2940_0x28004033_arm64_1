package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class gi {

    /* renamed from: a, reason: collision with root package name */
    private float f31022a;

    /* renamed from: b, reason: collision with root package name */
    private float f31023b;

    /* renamed from: c, reason: collision with root package name */
    private float f31024c;

    public gi(float f16, float f17, float f18) {
        this.f31022a = f16;
        this.f31023b = f17;
        this.f31024c = f18;
        double dE = e();
        if (dE != 0.0d) {
            this.f31022a = (float) (this.f31022a / dE);
            this.f31023b = (float) (this.f31023b / dE);
            this.f31024c = (float) (this.f31024c / dE);
        }
    }

    private static gi b(gi giVar) {
        return new gi(-giVar.f31022a, -giVar.f31023b, -giVar.f31024c);
    }

    private float c() {
        return this.f31023b;
    }

    private float d() {
        return this.f31024c;
    }

    private double e() {
        float f16 = this.f31022a;
        float f17 = this.f31023b;
        float f18 = (f16 * f16) + (f17 * f17);
        float f19 = this.f31024c;
        return Math.sqrt(f18 + (f19 * f19));
    }

    private void f() {
        double dE = e();
        if (dE == 0.0d) {
            return;
        }
        this.f31022a = (float) (this.f31022a / dE);
        this.f31023b = (float) (this.f31023b / dE);
        this.f31024c = (float) (this.f31024c / dE);
    }

    public final float[] a() {
        return new float[]{this.f31022a, this.f31023b, this.f31024c};
    }

    public final String toString() {
        return this.f31022a + "," + this.f31023b + "," + this.f31024c;
    }

    private static gi a(gi giVar, gi giVar2) {
        return new gi(giVar.f31022a + giVar2.f31022a, giVar.f31023b + giVar2.f31023b, giVar.f31024c + giVar2.f31024c);
    }

    private float b() {
        return this.f31022a;
    }

    private double c(gi giVar) {
        return (Math.acos((((this.f31022a * giVar.f31022a) + (this.f31023b * giVar.f31023b)) + (this.f31024c * giVar.f31024c)) / (e() * giVar.e())) * 180.0d) / 3.141592653589793d;
    }

    private static gi a(gi giVar) {
        float f16 = giVar.f31022a;
        float f17 = giVar.f31023b;
        float fE = (float) (f16 / giVar.e());
        float fE2 = (float) ((-f17) / giVar.e());
        gi giVar2 = new gi(fE, fE2, 0.0f);
        return (Math.acos(((double) (((giVar2.f31022a * giVar.f31022a) + (giVar2.f31023b * giVar.f31023b)) + (giVar2.f31024c * giVar.f31024c))) / (giVar2.e() * giVar.e())) * 180.0d) / 3.141592653589793d != 90.0d ? new gi(-fE, -fE2, 0.0f) : giVar2;
    }
}
