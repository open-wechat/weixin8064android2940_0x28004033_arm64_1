package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.km3;
import wq4.vs3;

/* loaded from: classes6.dex */
public final class b implements sj1.z {

    /* renamed from: a */
    public final /* synthetic */ q5 f172229a;

    /* renamed from: b */
    public final /* synthetic */ c f172230b;

    public b(q5 q5Var, c cVar) {
        this.f172229a = q5Var;
        this.f172230b = cVar;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        String str;
        boolean zI = (transferRequestInfo == null || (str = transferRequestInfo.f88495e) == null) ? false : vk4.i.i(str);
        if (!zI) {
            this.f172229a.a("interceptRequest url is not GameCenterUrl ", null);
        }
        return !zI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sj1.z
    public void b(TransferResultInfo result) throws JSONException {
        kotlin.jvm.internal.o.g(result, "result");
        vs3 vs3Var = result.f88509f;
        JSONObject jSONObject = new JSONObject();
        ((vk1.m) ((sj1.y) rg0.j1.s(sj1.y.class))).getClass();
        jSONObject.put("h5auth", result.f88510g ? 1 : 0);
        jSONObject.put("retry", result.f88511h ? 1 : 0);
        q5 q5Var = this.f172229a;
        if (vs3Var == null) {
            String str = result.f88508e;
            q5Var.a(str == null || str.length() == 0 ? this.f172230b.f() + " failed" : result.f88508e, jSONObject);
            return;
        }
        Object obj = vs3Var.f412795e;
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("err_desc", obj);
        Object obj2 = vs3Var.f412796f;
        jSONObject.put("respJson", obj2 != null ? obj2 : "");
        LinkedList<km3> header = vs3Var.f412797g;
        kotlin.jvm.internal.o.f(header, "header");
        if (!header.isEmpty()) {
            JSONObject jSONObject2 = new JSONObject();
            for (km3 km3Var : header) {
                String str2 = km3Var.f403255d;
                if ((str2 == null || str2.length() == 0) == false) {
                    jSONObject2.put(km3Var.f403255d, km3Var.f403256e);
                }
            }
            jSONObject.put("header", jSONObject2);
        }
        if (vs3Var.f412794d == 0) {
            q5Var.a(null, jSONObject);
            return;
        }
        q5Var.a("failed " + vs3Var.f412794d, jSONObject);
    }
}
