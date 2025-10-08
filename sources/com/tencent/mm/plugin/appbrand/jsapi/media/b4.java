package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;

/* loaded from: classes8.dex */
public class b4 implements cd1.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f76896d;

    public b4(o4 o4Var, Context context) {
        this.f76896d = context;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "onLocationChange error, errCode: %d.", Integer.valueOf(i16));
            return;
        }
        this.f76896d.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e() + "_locCache", 0).edit().putString("locStr", ((int) (aVar.f22952a * 1000000.0d)) + "," + ((int) (aVar.f22953b * 1000000.0d))).apply();
        ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).h("wgs84", this, null);
    }
}
