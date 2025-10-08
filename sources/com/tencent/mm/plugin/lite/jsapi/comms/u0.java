package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.feature.emoji.api.p6;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/u0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class u0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonOpenDetailVC", "invoke: " + jSONObject, null);
        String productId = jSONObject != null ? jSONObject.optString("pid") : null;
        int iOptInt = jSONObject != null ? jSONObject.optInt("emotionScene", 47) : 47;
        int iOptInt2 = jSONObject != null ? jSONObject.optInt("precedingScene", 17) : 17;
        String strOptString = jSONObject != null ? jSONObject.optString("requestID") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        if (productId == null || productId.length() == 0) {
            this.f134947f.a("emoticonOpenDetailVC:fail_missing arguments");
            return;
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
        r3Var.getClass();
        kotlin.jvm.internal.o.g(productId, "productId");
        vj.c0 c0Var = new vj.c0(productId);
        c0Var.f383170a = iOptInt;
        c0Var.f383223f = iOptInt2;
        c0Var.f383172c = strOptString;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(r3Var.f62610d, "emoticon liteapp service not found", null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(contextC, c0Var);
        }
        this.f134947f.b();
    }
}
