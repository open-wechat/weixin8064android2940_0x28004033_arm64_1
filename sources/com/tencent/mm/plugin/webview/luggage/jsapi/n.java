package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n extends s5 {
    @Override // zc.c
    public String b() {
        return "addToEmoticon";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToEmotion", "invoke", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddToEmotion", "bundle is null", null);
            q5Var.a("null_data", null);
            return;
        }
        String strOptString = jSONObjectE.optString("base64DataString");
        String strOptString2 = jSONObjectE.optString("thumbUrl");
        String strOptString3 = jSONObjectE.optString("url");
        if (x8.K0(strOptString)) {
            if (x8.K0(strOptString3)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddToEmotion", "doAddToEmoticon base64DataString is null and url is null", null);
                q5Var.a("base64DataString_and_url_is_null", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToEmotion", "doAddToEmoticon use url:%s", strOptString3);
            r6 r6Var = new r6(context.getCacheDir(), rj.k.g(strOptString3.getBytes()));
            if (!r6Var.m()) {
                wu0.f fVar = new wu0.f();
                fVar.f417281b = true;
                fVar.f417285f = r6Var.o();
                fVar.f417304y = new Object[]{r6Var.o()};
                ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).ga().j(strOptString3, null, fVar.a(), new m(this, strOptString3, context, strOptString2, q5Var));
                return;
            }
            String strQ = w6.q(r6Var.t());
            com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
            ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
            String strG = ru1.m.g();
            ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
            String strP = EmojiLogic.p(strG, "", strQ);
            if (!w6.k(strP)) {
                w6.c(r6Var.o(), strP);
            }
            f(context, strQ, strOptString2, q5Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToEmotion", "doAddToEmoticon use base64DataString", null);
        int iIndexOf = strOptString.indexOf(";base64,");
        try {
            byte[] bArrDecode = Base64.decode(iIndexOf != -1 ? strOptString.substring(iIndexOf + 8, strOptString.length()) : "", 0);
            if (x8.M0(bArrDecode)) {
                q5Var.a("fail", null);
                return;
            }
            String strG2 = rj.k.g(bArrDecode);
            com.tencent.mm.feature.emoji.api.x5 x5Var2 = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
            ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
            String strG3 = ru1.m.g();
            ((com.tencent.mm.feature.emoji.o0) x5Var2).getClass();
            String strP2 = EmojiLogic.p(strG3, "", strG2);
            if (!w6.k(strP2) || !w6.q(strP2).equalsIgnoreCase(strG2)) {
                w6.T(strP2, bArrDecode, 0, bArrDecode.length);
            }
            f(context, strG2, strOptString2, q5Var);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddToEmotion", "doAddToEmoticon error:" + e16.getMessage(), null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void f(Context context, String str, String str2, q5 q5Var) {
        com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
        ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
        String strG = ru1.m.g();
        ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
        String strP = EmojiLogic.p(strG, "", str);
        IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).fa(str);
        if (iEmojiInfoFa == null && w6.k(strP)) {
            int i16 = com.tencent.mm.sdk.platformtools.y1.c(strP) ? 2 : 1;
            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            emojiInfo.field_md5 = str;
            emojiInfo.field_catalog = 65;
            emojiInfo.field_type = i16;
            emojiInfo.field_size = (int) w6.l(strP);
            emojiInfo.field_temp = 1;
            emojiInfo.field_thumbUrl = str2;
            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).aa(emojiInfo);
            iEmojiInfoFa = emojiInfo;
        }
        if (iEmojiInfoFa == null) {
            q5Var.a("fail", null);
            return;
        }
        boolean zAa = ((com.tencent.mm.feature.emoji.s0) ((com.tencent.mm.feature.emoji.api.y5) bv4.n0.c(com.tencent.mm.feature.emoji.api.y5.class))).aa(context, iEmojiInfoFa, 18, nt0.w1.s());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToEmotion", "doAddAction %b", Boolean.valueOf(zAa));
        if (zAa) {
            q5Var.a(null, null);
        } else {
            q5Var.a("fail", null);
        }
    }
}
