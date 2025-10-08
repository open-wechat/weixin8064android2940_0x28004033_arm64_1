package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.gd;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public final class bw implements gd.a {

    /* renamed from: a, reason: collision with root package name */
    public static final double f30486a = 1.0d;

    /* renamed from: d, reason: collision with root package name */
    private static final gg f30487d = new gg(1.0d);

    /* renamed from: b, reason: collision with root package name */
    fu f30488b;

    /* renamed from: c, reason: collision with root package name */
    double f30489c;

    public bw(LatLng latLng, double d16) {
        this.f30488b = f30487d.d(latLng);
        if (d16 >= 0.0d) {
            this.f30489c = d16;
        } else {
            this.f30489c = 1.0d;
        }
    }

    private LatLng b() {
        return f30487d.b(this.f30488b);
    }

    private double c() {
        return this.f30489c;
    }

    @Override // com.tencent.mapsdk.internal.gd.a
    public final fu a() {
        return this.f30488b;
    }

    private void a(LatLng latLng) {
        this.f30488b = f30487d.d(latLng);
    }

    private void a(double d16) {
        if (d16 >= 0.0d) {
            this.f30489c = d16;
        } else {
            this.f30489c = 1.0d;
        }
    }

    public bw(LatLng latLng) {
        this(latLng, 1.0d);
    }
}
