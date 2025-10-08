package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.feature.emoji.api.p6;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class a3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {

    /* renamed from: e, reason: collision with root package name */
    public final String f131177e = "JsApiOpenStoreEmoticonDetailPage";

    @Override // zc.c
    public String b() {
        return "openStoreEmoticonDetailPage";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        Object obj = com.tencent.mm.plugin.webview.luggage.util.g.e(str).get("productId");
        String productId = obj instanceof String ? (String) obj : null;
        if (productId == null || productId.length() == 0) {
            if (q5Var != null) {
                q5Var.a("openStoreEmoticonDetailPage:fail empty productId", null);
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.g(productId, "productId");
        System.currentTimeMillis();
        if (((p6) bv4.n0.c(p6.class)) != null) {
            if (q5Var != null) {
                q5Var.a("openStoreEmoticonDetailPage:ok", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(this.f131177e, "emoticon liteapp service not found", null);
            if (q5Var != null) {
                q5Var.a("openStoreEmoticonDetailPage:fail unable to get service", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
