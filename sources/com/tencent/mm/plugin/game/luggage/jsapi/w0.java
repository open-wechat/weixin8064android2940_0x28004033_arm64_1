package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import org.json.JSONObject;
import wq4.af0;

/* loaded from: classes10.dex */
public final class w0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getStoreEmoticonImage";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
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
        if (x8.K0(strOptString)) {
            q5Var.a("invalid_params", null);
            return;
        }
        IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.k0) ((v5) bv4.n0.c(v5.class))).fa(strOptString);
        if (iEmojiInfoFa != null) {
            EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfoFa;
            if (up4.a.b(emojiInfo.i0())) {
                f(iEmojiInfoFa, q5Var);
                return;
            } else {
                emojiInfo.c0(context);
                f(iEmojiInfoFa, q5Var);
                return;
            }
        }
        String strOptString2 = jSONObjectE.optString("product_id");
        if (!x8.K0(strOptString2)) {
            ((com.tencent.mm.feature.emoji.k0) ((v5) bv4.n0.c(v5.class))).getClass();
            EmojiInfo emojiInfo2 = new EmojiInfo();
            emojiInfo2.field_md5 = strOptString;
            emojiInfo2.field_groupId = strOptString2;
            w5 w5Var = (w5) bv4.n0.c(w5.class);
            v0 v0Var = new v0(q5Var, this, context);
            ((com.tencent.mm.feature.emoji.m0) w5Var).getClass();
            up.h.f374649a.c(emojiInfo2, v0Var);
            return;
        }
        String strOptString3 = jSONObjectE.optString("emojiInfoBufferBase64");
        if (strOptString3 == null || strOptString3.length() == 0) {
            q5Var.a("productId is null and emojiInfoBufferBase64 is null", null);
            return;
        }
        byte[] bArrDecode = Base64.decode(strOptString3, 2);
        af0 af0Var = new af0();
        af0Var.parseFrom(bArrDecode);
        String str2 = af0Var.f394713d;
        if (str2 == null || str2.length() == 0) {
            q5Var.a("emojiInfoBufferBase64 cast to emojiInfo error", null);
            return;
        }
        ((com.tencent.mm.feature.emoji.k0) ((v5) bv4.n0.c(v5.class))).getClass();
        EmojiInfo emojiInfo3 = new EmojiInfo();
        emojiInfo3.field_md5 = af0Var.f394713d;
        emojiInfo3.field_groupId = af0Var.f394719m;
        emojiInfo3.field_aeskey = af0Var.f394718i;
        emojiInfo3.field_cdnUrl = af0Var.f394717h;
        emojiInfo3.field_externUrl = af0Var.f394720n;
        emojiInfo3.field_externMd5 = af0Var.f394721o;
        w5 w5Var2 = (w5) bv4.n0.c(w5.class);
        v0 v0Var2 = new v0(q5Var, this, context);
        ((com.tencent.mm.feature.emoji.m0) w5Var2).getClass();
        up.h.f374649a.c(emojiInfo3, v0Var2);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void f(IEmojiInfo iEmojiInfo, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        String strEncodeToString;
        try {
            String strI0 = iEmojiInfo.i0();
            if (strI0 == null || strI0.length() == 0) {
                strEncodeToString = null;
            } else {
                InputStream inputStreamF = w6.F(strI0);
                kotlin.jvm.internal.o.f(inputStreamF, "openRead(...)");
                byte[] bArr = new byte[inputStreamF.available()];
                inputStreamF.read(bArr);
                inputStreamF.close();
                strEncodeToString = Base64.encodeToString(bArr, 2);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("base64GifData", strEncodeToString);
            q5Var.a(null, jSONObject);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("JsApiGetStoreEmoticonImage", e16, null, new Object[0]);
            q5Var.a("fail", null);
        }
    }
}
