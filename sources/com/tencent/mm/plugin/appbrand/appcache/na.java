package com.tencent.mm.plugin.appbrand.appcache;

import gl.oc;

/* loaded from: classes4.dex */
public final class na extends gc1.e {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f71291f = la.f71261t;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.i0 f71292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(ht4.i0 db6) {
        super(db6, la.f71260s, "WxaPluginCodeVersionInfo", oc.f251589h);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f71292e = db6;
    }

    public final String x0(String id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        la laVar = new la();
        laVar.field_pluginAppID = id6;
        laVar.field_pluginAppVersion = i16;
        String str = get(laVar, new String[0]) ? laVar.field_pluginStringVersion : null;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WxaPluginCodeVersionInfoStorage", "getPluginStringVersion with id:" + id6 + " version:" + i16 + ", returns:" + str, null);
        return str;
    }
}
