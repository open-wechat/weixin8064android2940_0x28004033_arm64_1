package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate;

/* loaded from: classes11.dex */
public final class fu implements Coordinate {

    /* renamed from: a, reason: collision with root package name */
    public double f30905a;

    /* renamed from: b, reason: collision with root package name */
    public double f30906b;

    public fu() {
    }

    private fu b(double d16, double d17) {
        return new fu(this.f30905a + d16, this.f30906b + d17);
    }

    private fu c(double d16, double d17) {
        return new fu(this.f30905a - d16, this.f30906b - d17);
    }

    private fu d(double d16, double d17) {
        return new fu(this.f30905a * d16, this.f30906b * d17);
    }

    private static boolean e(double d16, double d17) {
        return Double.compare(d16, d17) != 0 && Math.abs(d16 - d17) > 1.0E-6d;
    }

    public final void a(double d16, double d17) {
        this.f30905a = d16;
        this.f30906b = d17;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fu) {
            fu fuVar = (fu) obj;
            if (!e(this.f30905a, fuVar.f30905a) && !e(this.f30906b, fuVar.f30906b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final void setX(double d16) {
        this.f30905a = d16;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final void setY(double d16) {
        this.f30906b = d16;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final void setZ(double d16) {
    }

    public final String toString() {
        return this.f30905a + "," + this.f30906b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final double x() {
        return this.f30905a;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final double y() {
        return this.f30906b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final double z() {
        return 0.0d;
    }

    public fu(double d16, double d17) {
        this.f30905a = d16;
        this.f30906b = d17;
    }

    private fu b(fu fuVar) {
        return new fu(this.f30905a - fuVar.f30905a, this.f30906b - fuVar.f30906b);
    }

    private float c(fu fuVar) {
        return fuVar.b(this).b();
    }

    private fu d() {
        double dB = 1.0d / b();
        return new fu(this.f30905a * dB, this.f30906b * dB);
    }

    private boolean a() {
        double d16 = this.f30905a;
        if (d16 < 0.0d || d16 > 1.0d) {
            return false;
        }
        double d17 = this.f30906b;
        return d17 >= 0.0d && d17 <= 1.0d;
    }

    private fu c() {
        double dB = 1.0d / b();
        return new fu(this.f30905a * dB, this.f30906b * dB);
    }

    private fu a(fu fuVar) {
        return new fu(this.f30905a + fuVar.f30905a, this.f30906b + fuVar.f30906b);
    }

    private float b() {
        return (float) Math.hypot(this.f30905a, this.f30906b);
    }

    private fu a(double d16) {
        return new fu(this.f30905a * d16, this.f30906b * d16);
    }

    private fu a(int i16) {
        double d16 = this.f30905a;
        double d17 = this.f30906b;
        int i17 = 0;
        while (i17 < i16) {
            double d18 = -d16;
            i17++;
            d16 = d17;
            d17 = d18;
        }
        return new fu(d16, d17);
    }

    private fu a(float f16) {
        double d16 = f16;
        return new fu((float) ((Math.cos(d16) * this.f30905a) - (Math.sin(d16) * this.f30906b)), (float) ((Math.sin(d16) * this.f30905a) + (Math.cos(d16) * this.f30906b)));
    }

    private fu a(fu fuVar, float f16) {
        fu fuVarB = b(fuVar);
        double d16 = f16;
        fu fuVar2 = new fu((float) ((Math.cos(d16) * fuVarB.f30905a) - (Math.sin(d16) * fuVarB.f30906b)), (float) ((Math.sin(d16) * fuVarB.f30905a) + (Math.cos(d16) * fuVarB.f30906b)));
        return new fu(fuVar2.f30905a + fuVar.f30905a, fuVar2.f30906b + fuVar.f30906b);
    }
}
