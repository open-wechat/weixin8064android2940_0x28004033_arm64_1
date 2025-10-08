package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.feature.emoji.api.o6;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/s0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class s0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonOpenBrowseVC", "invoke: " + jSONObject, null);
        String strOptString = jSONObject != null ? jSONObject.optString("md5") : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("emojiInfoBuf") : null;
        int iOptInt = jSONObject != null ? jSONObject.optInt("emotionScene", 47) : 47;
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("halfScreen", false) : false;
        if (strOptString == null || strOptString.length() == 0) {
            this.f134947f.a("emoticonOpenBrowseVC:fail_missing arguments");
            return;
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        ((com.tencent.mm.feature.emoji.r3) o6Var).Ra(contextC, strOptString, strOptString2, Integer.valueOf(iOptInt), zOptBoolean);
        this.f134947f.b();
    }
}
