package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.o6;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import vj.o7;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/e0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class e0 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public o7 f135024g;

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonDoMoreAction", "doMoreAction: " + jSONObject, null);
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("md5");
            kotlin.jvm.internal.o.d(strOptString);
            if (!(strOptString.length() > 0)) {
                strOptString = null;
            }
            if (strOptString == null) {
                this.f134947f.a("Missing or empty md5 parameter");
                return;
            }
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            Object objHb = g0Var != null ? ((com.tencent.mm.feature.lite.i) g0Var).Hb(this.f134946e.f335423a, "EmotionMsgBrowseLogicData") : null;
            o7 o7Var = objHb instanceof o7 ? (o7) objHb : null;
            if (o7Var == null) {
                kotlin.jvm.internal.o.d(jSONObject.optString("emojiInfoBuf"));
                if (!(!wk5.n0.K(r7))) {
                    this.f134947f.a("emojiInfoBuf is isBlank");
                    return;
                }
                o6 o6Var = (o6) bv4.n0.c(o6.class);
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                ((com.tencent.mm.feature.emoji.r3) o6Var).ma(contextC, null, jSONObject);
                return;
            }
            this.f135024g = o7Var;
            IEmojiInfo iEmojiInfo = o7Var.f383252b;
            if (iEmojiInfo == null) {
                this.f134947f.a("invalid emojiInfo");
                return;
            }
            if (!strOptString.equals(iEmojiInfo.N0())) {
                this.f134947f.a("no emojiMsgWrap for md5: ".concat(strOptString));
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiEmoticonDoMoreAction", "no emojiMsgWrap for md5: %s", strOptString);
                return;
            }
            if (this.f135024g != null) {
                o6 o6Var2 = (o6) bv4.n0.c(o6.class);
                Context contextC2 = c();
                kotlin.jvm.internal.o.f(contextC2, "getContext(...)");
                ((com.tencent.mm.feature.emoji.r3) o6Var2).ma(contextC2, this.f135024g, null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            this.f134947f.a("data is null");
        }
    }
}
