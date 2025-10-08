package com.tencent.mm.sdk.platformtools;

import android.net.wifi.WifiInfo;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f182438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(t0 t0Var) {
        super(0);
        this.f182438d = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WifiInfo wifiInfo = this.f182438d.f182497a;
        return Integer.valueOf(wifiInfo != null ? wifiInfo.getNetworkId() : 0);
    }
}
