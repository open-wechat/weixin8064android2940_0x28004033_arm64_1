package com.tencent.mm.plugin.webview.ui.tools.liteappapi;

import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import g94.m;
import h94.v;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wa0.u;
import xa0.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/liteappapi/i;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class i extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiUpdateSearchReddotTimeStamps", "[updateSearchReddotTimeStamps] appId = " + str + ", data = " + jSONObject, null);
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                long jOptLong = jSONObject.optLong("reddotTimeStamps", 0L);
                ((u) ((z) n0.c(z.class))).getClass();
                ((m) ((v) n0.c(v.class))).aa().J(jOptLong);
                if (jSONObject2.put("ret", 0) == null) {
                    jSONObject2.put("ret", -1);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.LiteAppJsApiUpdateSearchReddotTimeStamps", e16, "updateSearchReddotTimeStamps", new Object[0]);
                jSONObject2.put("ret", -1);
            }
        } else {
            jSONObject2.put("ret", -1);
        }
        this.f134947f.d(jSONObject2, false);
    }
}
