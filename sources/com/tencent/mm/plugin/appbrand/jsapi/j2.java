package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.DoFavoriteEvent;

/* loaded from: classes4.dex */
public abstract class j2 {
    public static final int a(String str, String str2, String str3) {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        vz1.d4 d4Var = (vz1.d4) bv4.n0.c(vz1.d4.class);
        String strA = ff.a(str, str2, str3);
        ((com.tencent.mm.pluginsdk.model.y1) d4Var).getClass();
        com.tencent.mm.pluginsdk.model.x1.i(doFavoriteEvent, 6, str, strA, "", true);
        doFavoriteEvent.e();
        int i16 = doFavoriteEvent.f51438h.f212683a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "doFavoriteMainProcess, ret: " + i16, null);
        return i16;
    }
}
