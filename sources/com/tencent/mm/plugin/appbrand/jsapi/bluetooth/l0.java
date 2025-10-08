package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f75581d = new l0();

    public l0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
        if (v0Var == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "initializer#backgroundRunningManagerService, service is null", null);
        }
        return v0Var;
    }
}
