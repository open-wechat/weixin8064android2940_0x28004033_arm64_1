package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import vj.o7;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/i1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class i1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String str2;
        Object objHb;
        String msgContent;
        long j16;
        String roomId;
        String str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSingleOperation", "invoke: " + jSONObject, null);
        String strOptString = jSONObject != null ? jSONObject.optString("md5") : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("emojiInfoBuf") : null;
        int iOptInt = jSONObject != null ? jSONObject.optInt("opType", 0) : 0;
        int iOptInt2 = jSONObject != null ? jSONObject.optInt("emotionScene", 47) : 47;
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("hideOperateOK") : false;
        if (strOptString == null || strOptString.length() == 0) {
            this.f134947f.a("emoticonSingleOperation:fail_missing arguments");
            return;
        }
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        if (g0Var != null) {
            str2 = strOptString;
            objHb = ((com.tencent.mm.feature.lite.i) g0Var).Hb(this.f134946e.f335423a, "EmotionMsgBrowseLogicData");
        } else {
            str2 = strOptString;
            objHb = null;
        }
        o7 o7Var = objHb instanceof o7 ? (o7) objHb : null;
        if (o7Var != null) {
            msgContent = o7Var.f383258h;
            roomId = o7Var.f383256f;
            str3 = o7Var.f383253c;
            j16 = o7Var.f383257g;
        } else {
            msgContent = "";
            j16 = 0;
            roomId = "";
            str3 = null;
        }
        if (iOptInt == 1) {
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            Context contextC = c();
            kotlin.jvm.internal.o.f(contextC, "getContext(...)");
            ((com.tencent.mm.feature.emoji.r3) o6Var).aa(contextC, str2, strOptString2, iOptInt2, zOptBoolean);
        } else if (iOptInt == 2) {
            o6 o6Var2 = (o6) bv4.n0.c(o6.class);
            Context contextC2 = c();
            kotlin.jvm.internal.o.f(contextC2, "getContext(...)");
            ((com.tencent.mm.feature.emoji.r3) o6Var2).Pa(contextC2, str2, strOptString2);
        } else if (iOptInt == 3) {
            o6 o6Var3 = (o6) bv4.n0.c(o6.class);
            Context contextC3 = c();
            kotlin.jvm.internal.o.f(contextC3, "getContext(...)");
            com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var3;
            r3Var.getClass();
            String md52 = str2;
            kotlin.jvm.internal.o.g(md52, "md5");
            EmojiInfo emojiInfoDa = r3Var.da(md52, strOptString2);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextC3);
            b4Var.f198357g = 2;
            b4Var.f198353c = contextC3.getText(R.string.ggc);
            new lq.e(contextC3, emojiInfoDa, null, new com.tencent.mm.feature.emoji.b3(b4Var.c(), contextC3, emojiInfoDa));
        } else {
            if (iOptInt != 4) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiEmoticonSingleOperation", "unable to handle unkown opType:" + iOptInt, null);
                this.f134947f.a("emoticonSingleOperation:fail_missing arguments");
                return;
            }
            o6 o6Var4 = (o6) bv4.n0.c(o6.class);
            Context contextC4 = c();
            kotlin.jvm.internal.o.f(contextC4, "getContext(...)");
            com.tencent.mm.feature.emoji.r3 r3Var2 = (com.tencent.mm.feature.emoji.r3) o6Var4;
            r3Var2.getClass();
            kotlin.jvm.internal.o.g(msgContent, "msgContent");
            kotlin.jvm.internal.o.g(roomId, "roomId");
            if (qy1.d.g().l("clicfg_emoji_expose_config_switch_android", false, false, true)) {
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
                bundle.putString("query", "{\"scene\":51}");
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(msgContent);
                bundle2.putStringArrayList("k_outside_expose_proof_item_list", arrayList);
                if (x8.K0(roomId)) {
                    bundle2.putString("k_username", str3);
                } else {
                    bundle2.putString("k_username", roomId);
                }
                bundle2.putLong("k_expose_msg_id", j16);
                bundle2.putInt("k_expose_msg_type", 47);
                bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
                com.tencent.mm.sdk.platformtools.m2.j(r3Var2.f62610d, "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
                i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
                if (g0Var2 != null) {
                    ((com.tencent.mm.feature.lite.i) g0Var2).ae(contextC4, bundle, true, false, new com.tencent.mm.feature.emoji.p2(r3Var2, contextC4, msgContent, roomId, str3, j16));
                }
            } else {
                r3Var2.ga(contextC4, msgContent, roomId, str3, j16);
            }
        }
        this.f134947f.b();
    }
}
