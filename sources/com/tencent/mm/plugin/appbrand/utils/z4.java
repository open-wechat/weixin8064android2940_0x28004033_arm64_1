package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public final class z4 implements com.tencent.mm.plugin.appbrand.jsapi.s1 {
    public boolean a() {
        return (com.tencent.mm.sdk.platformtools.a0.f181955j && com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("gprs_alert", true)) ? false : true;
    }
}
