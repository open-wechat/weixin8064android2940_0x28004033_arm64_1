package com.tencent.mm.sdk.platformtools;

import android.net.wifi.WifiInfo;

/* loaded from: classes9.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f182416d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(t0 t0Var) {
        super(0);
        this.f182416d = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WifiInfo wifiInfo = this.f182416d.f182497a;
        return Integer.valueOf(wifiInfo != null ? wifiInfo.getIpAddress() : 0);
    }
}
