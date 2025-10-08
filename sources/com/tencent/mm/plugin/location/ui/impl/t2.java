package com.tencent.mm.plugin.location.ui.impl;

import android.location.Location;
import com.tencent.mm.plugin.location.model.LocationInfo;

/* loaded from: classes13.dex */
public class t2 implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ p2 f136228d;

    public t2(p2 p2Var) {
        this.f136228d = p2Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return false;
        }
        double d19 = f17;
        if (d19 == 0.0d && f16 == 0.0d) {
            return true;
        }
        p2 p2Var = this.f136228d;
        LocationInfo locationInfo = p2Var.f136062h;
        double d26 = locationInfo.f135915e;
        double d27 = locationInfo.f135916f;
        locationInfo.f135915e = d19;
        double d28 = f16;
        locationInfo.f135916f = d28;
        o20.h hVar = new o20.h(d19, d28);
        hVar.f316080f = locationInfo.f135914d;
        ((ru0.g) p2Var.f136065n).b(hVar, p2Var.f136075x);
        p2Var.G = new Location("");
        p2Var.G.setLongitude(p2Var.f136062h.f135916f);
        p2Var.G.setLatitude(p2Var.f136062h.f135915e);
        this.f136228d.E(d28, d19, i16, d16);
        return true;
    }
}
