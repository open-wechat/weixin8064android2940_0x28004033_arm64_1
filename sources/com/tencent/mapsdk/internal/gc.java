package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate;

/* loaded from: classes11.dex */
public final class gc implements Coordinate, Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public static final double f31001a = 2.003750834E7d;

    /* renamed from: b, reason: collision with root package name */
    public double f31002b = Double.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public double f31003c = Double.MIN_VALUE;

    public gc(double d16, double d17) {
        setX(d16);
        setY(d17);
    }

    private double a() {
        return this.f31002b;
    }

    private double b() {
        return this.f31003c;
    }

    private gc c() {
        return new gc(this.f31003c, this.f31002b);
    }

    public final /* synthetic */ Object clone() {
        return new gc(this.f31003c, this.f31002b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj.hashCode() != hashCode() || !(obj instanceof gc)) {
            return false;
        }
        gc gcVar = (gc) obj;
        return Double.doubleToLongBits(gcVar.f31003c) == Double.doubleToLongBits(this.f31003c) && Double.doubleToLongBits(gcVar.f31002b) == Double.doubleToLongBits(this.f31002b);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f31003c);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f31002b);
        return ((((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final void setX(double d16) {
        this.f31003c = Math.max(-2.003750834E7d, Math.min(2.003750834E7d, d16));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final void setY(double d16) {
        this.f31002b = Math.max(-2.003750834E7d, Math.min(2.003750834E7d, d16));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final void setZ(double d16) {
    }

    public final String toString() {
        return "x=" + this.f31003c + ",y=" + this.f31002b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final double x() {
        return this.f31003c;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final double y() {
        return this.f31002b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate
    public final double z() {
        return 0.0d;
    }
}
