package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {

    /* renamed from: e */
    public final String f131221e = "MicroMsg.JsApiBrowseEmoticonView";

    @Override // zc.c
    public String b() {
        return "browseEmoticonView";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null || context == null || q5Var == null) {
            if (q5Var != null) {
                q5Var.a("invalid_params", null);
                return;
            }
            return;
        }
        String strOptString = jSONObjectE.optString("md5");
        String strOptString2 = jSONObjectE.optString("product_id");
        if (x8.K0(strOptString)) {
            q5Var.a("invalid_params", null);
            return;
        }
        IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.k0) ((v5) bv4.n0.c(v5.class))).fa(strOptString);
        IEmojiInfo iEmojiInfo = iEmojiInfoFa;
        if (iEmojiInfoFa == null) {
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString2);
            ((com.tencent.mm.feature.emoji.k0) ((v5) bv4.n0.c(v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            emojiInfo.field_catalog = 84;
            emojiInfo.field_reserved4 |= 1;
            emojiInfo.field_groupId = strOptString2;
            emojiInfo.field_md5 = strOptString;
            iEmojiInfo = emojiInfo;
        }
        kotlin.jvm.internal.o.d(strOptString);
        vj.u uVar = new vj.u(strOptString, iEmojiInfo);
        uVar.f383171b = true;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f131221e, "unable to get emoticon liteapp feature service", null);
            q5Var.a(null, null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(context, uVar);
            q5Var.a(null, null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
