package com.tencent.mm.sdk.platformtools;

import android.net.wifi.WifiInfo;

/* loaded from: classes9.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f182458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var) {
        super(0);
        this.f182458d = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WifiInfo wifiInfo = this.f182458d.f182497a;
        Integer numValueOf = Integer.valueOf(wifiInfo != null ? wifiInfo.getRssi() : 0);
        m2.j("MicroMsg.ConnectivityCompat", "getRssi " + numValueOf.intValue(), null);
        return numValueOf;
    }
}
