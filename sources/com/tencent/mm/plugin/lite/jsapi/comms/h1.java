package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/h1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class h1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        JSONObject emojiJson;
        String strOptString = jSONObject != null ? jSONObject.optString("chatId") : null;
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "chatUserName is null or empty", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "onSetSearchTagResult data: " + jSONObject, null);
        String strOptString2 = jSONObject != null ? jSONObject.optString("content") : null;
        if (strOptString2 == null || strOptString2.length() == 0) {
            emojiJson = null;
        } else {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strOptString2).optJSONArray("items");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    emojiJson = jSONArrayOptJSONArray.optJSONObject(0);
                    if (emojiJson == null) {
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "Error parsing content JSON", e16);
            }
            emojiJson = null;
        }
        if (emojiJson == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "setSearchTagResult failed, emojiContent is null or empty", null);
            this.f134947f.a(StateEvent.ProcessResult.FAILED);
            return;
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        g1 g1Var = new g1(this);
        com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
        r3Var.getClass();
        kotlin.jvm.internal.o.g(emojiJson, "emojiJson");
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = emojiJson.optString("md5");
        emojiInfo.field_type = emojiJson.optInt("type");
        emojiInfo.field_thumbUrl = emojiJson.optString("thumb");
        emojiInfo.field_encrypturl = emojiJson.optString("encryptUrl");
        emojiInfo.field_aeskey = emojiJson.optString("aesKey");
        emojiInfo.field_designerID = emojiJson.optString("designerId", "");
        emojiInfo.f183370u2 = emojiJson.optInt("pay", 0);
        emojiInfo.f183369t2 = emojiJson.optString("productName", "");
        emojiInfo.field_groupId = emojiJson.optString("productId", "");
        String str2 = "upload emoji, to username: " + strOptString + ", md5: " + emojiInfo.getMd5();
        String str3 = r3Var.f62610d;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (emojiInfo.f183370u2 == 1) {
            if (!x8.K0(emojiInfo.field_groupId)) {
                if (((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).T(emojiInfo.field_groupId)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str3, "buy and resend emoji", null);
                }
            }
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = "";
            aVar.f198335s = contextC.getString(R.string.j5f);
            aVar.A = true;
            aVar.f198338v = c05.b.a(contextC).getString(R.string.bup);
            aVar.E = new com.tencent.mm.feature.emoji.y2(emojiInfo, r3Var, contextC, g1Var, 1);
            aVar.f198339w = c05.b.a(contextC).getString(R.string.f46319sg);
            aVar.F = new com.tencent.mm.feature.emoji.z2(g1Var, 2);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(contextC, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            Window window = g0Var.getWindow();
            if (window != null) {
                window.setSoftInputMode(48);
                window.setFlags(131072, 131072);
            }
            g0Var.show();
            return;
        }
        if (com.tencent.mm.storage.r4.f().c().X1(emojiInfo.getMd5()) == null) {
            com.tencent.mm.storage.r4.f().c().insert(emojiInfo);
        }
        up.h.f374649a.e(emojiInfo, new com.tencent.mm.feature.emoji.q3(r3Var, emojiInfo));
        g1Var.invoke(0);
    }
}
