package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.DoFavoriteEvent;

/* loaded from: classes4.dex */
public abstract class o3 {
    public static final int a(String str, String str2) {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        int iB = gf.b(str);
        if (iB <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "doFavoriteMainProcess, durationS: " + iB, null);
            return Integer.MIN_VALUE;
        }
        String strA = gf.a(str, str2);
        if (strA == null || strA.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "doFavoriteMainProcess, thumbPath is empty", null);
            return Integer.MIN_VALUE;
        }
        ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
        com.tencent.mm.pluginsdk.model.x1.h(doFavoriteEvent, 6, str, strA, iB, "", "", true);
        doFavoriteEvent.e();
        int i16 = doFavoriteEvent.f51438h.f212683a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "doFavoriteMainProcess, ret: " + i16, null);
        return i16;
    }
}
