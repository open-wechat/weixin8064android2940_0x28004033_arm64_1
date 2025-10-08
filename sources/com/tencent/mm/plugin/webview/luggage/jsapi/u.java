package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class u extends s5 {
    @Override // zc.c
    public String b() {
        return "batchAddCard";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        String strOptString = bVar.f443392b.f380908c.optString("card_list");
        String string = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443453n.getString("srcUsername");
        String strU = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u();
        String strOptString2 = bVar.f443392b.f380908c.optString("consumedCardId");
        ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443453n.getString("KTemplateId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiBatchAddCard", "doBatchAddCard consumedCardId %s", strOptString2);
        Intent intent = new Intent();
        intent.putExtra("key_in_card_list", strOptString);
        intent.putExtra("key_from_scene", 7);
        intent.putExtra("src_username", string);
        intent.putExtra("js_url", strU);
        intent.putExtra("key_consumed_card_id", strOptString2);
        ((MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d).mmSetOnActivityResultCallback(new t(this, bVar));
        oq4.l.o(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, "card", ".ui.CardAddEntranceUI", intent, hashCode() & 65535, false);
    }
}
