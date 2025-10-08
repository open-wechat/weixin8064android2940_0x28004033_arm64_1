package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.km3;
import wq4.us3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/v5;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class v5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (str != null ? wk5.i0.l(str, "@pay", false) : false) {
            this.f134947f.a("this jsapi is not allowed in pay liteapp");
            return;
        }
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strVb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).vb(str);
        if (strVb != null) {
            boolean z17 = true;
            if (!(strVb.length() == 0)) {
                String strJ = qy1.d.g().j("clicfg_liteapp_transfer_android", "0", false, true);
                kotlin.jvm.internal.o.f(strJ, "getMulitExpt(...)");
                boolean zN = wk5.i0.n(strJ, "1", true);
                TransferRequestInfo transferRequestInfo = new TransferRequestInfo();
                transferRequestInfo.f88494d = zN ? 6 : 2;
                transferRequestInfo.f88496f = jSONObject.optString("scope");
                transferRequestInfo.f88495e = strVb;
                if (!zN) {
                    str = "";
                }
                transferRequestInfo.f88502o = str;
                us3 us3Var = new us3();
                us3Var.f411925d = jSONObject.optString("reqUrl");
                us3Var.f411927f = jSONObject.optInt("cgiCmdId");
                us3Var.f411926e = jSONObject.optString("reqBody");
                us3Var.f411929h = jSONObject.optInt(oa.b.METHOD);
                transferRequestInfo.f88498h = us3Var;
                transferRequestInfo.f88499i = jSONObject.optBoolean("is_security_check", false);
                String strOptString = jSONObject.optString("debug_env", "");
                kotlin.jvm.internal.o.d(strOptString);
                transferRequestInfo.f88505r = strOptString.length() > 0 ? ((vk1.m) ((sj1.y) rg0.j1.s(sj1.y.class))).b(strOptString) : "";
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("debug_cookies");
                if (jSONObjectOptJSONObject != null) {
                    transferRequestInfo.f88506s = jSONObjectOptJSONObject.optString("route_tag", "");
                }
                try {
                    String strOptString2 = jSONObject.optString("header");
                    kotlin.jvm.internal.o.d(strOptString2);
                    if (strOptString2.length() <= 0) {
                        z17 = false;
                    }
                    if (z17) {
                        JSONObject jSONObject2 = new JSONObject(strOptString2);
                        Iterator<String> itKeys = jSONObject2.keys();
                        kotlin.jvm.internal.o.d(itKeys);
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String strOptString3 = jSONObject2.optString(next);
                            LinkedList linkedList = transferRequestInfo.f88498h.f411928g;
                            km3 km3Var = new km3();
                            km3Var.f403255d = next;
                            km3Var.f403256e = strOptString3;
                            linkedList.push(km3Var);
                        }
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("LiteAppJsApiWebTransfer", e16, "parseTransferRequestInfo exception", new Object[0]);
                }
                ((vk1.m) ((sj1.y) rg0.j1.s(sj1.y.class))).c(transferRequestInfo, new u5(this));
                return;
            }
        }
        this.f134947f.a("get auth url fail");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
