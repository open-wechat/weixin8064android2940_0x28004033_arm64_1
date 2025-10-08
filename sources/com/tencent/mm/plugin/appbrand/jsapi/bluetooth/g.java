package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f75565a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final zc1.a0 f75566b = new zc1.a0();

    public final void a(String str, o oVar) {
        m2.j("MicroMsg.AppBrand.BluetoothAuthorizeStateQuickAccess", "addListener, appId: " + str, null);
        if (str == null || oVar == null) {
            return;
        }
        f75566b.d(str, oVar);
    }

    public final void b(String str, o oVar) {
        m2.j("MicroMsg.AppBrand.BluetoothAuthorizeStateQuickAccess", "removeListener, appId: " + str, null);
        if (str == null || oVar == null) {
            return;
        }
        f75566b.e(str, oVar);
    }
}
