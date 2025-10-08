package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class h2 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "openGameRegion";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameRegion", "invoke", null);
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443406d;
        mMActivity.mmSetOnActivityResultCallback(new g2(this, bVar, mMActivity));
        oq4.l.o(mMActivity, "game", ".ui.GameRegionSelectUI", null, hashCode() & 65535, false);
    }
}
