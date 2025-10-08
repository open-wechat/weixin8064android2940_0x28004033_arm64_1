package com.tencent.mm.xwebutil;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public class o0 extends ru0.s {

    /* renamed from: b */
    public final /* synthetic */ q0 f201486b;

    public o0(q0 q0Var) {
        this.f201486b = q0Var;
    }

    @Override // ru0.s
    public void a(boolean z16, double d16, double d17, int i16, double d18, double d19, double d26, String str, String str2, int i17) {
        m2.j("MicroMsg.MM.XWebMMLocationProxy", "onLocationChanged, longitude:%s, latitude:%s, locType:%s, spped:%s", Double.valueOf(d17), Double.valueOf(d16), Integer.valueOf(i16), Double.valueOf(d18));
        if (z16) {
            new q3(Looper.getMainLooper()).post(new m0(this, d16, d17, d19, d26, d18));
        } else {
            new q3(Looper.getMainLooper()).post(new n0(this));
        }
    }

    @Override // com.tencent.map.geolocation.sapp.TencentLocationListener
    public void onStatusUpdate(String str, int i16, String str2) {
        m2.j("MicroMsg.MM.XWebMMLocationProxy", "onStatusUpdate, name:%s, status:%s", str, Integer.valueOf(i16));
    }
}
