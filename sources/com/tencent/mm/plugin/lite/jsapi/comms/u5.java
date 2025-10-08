package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.km3;
import wq4.vs3;

/* loaded from: classes6.dex */
public final class u5 implements sj1.z {

    /* renamed from: a */
    public final /* synthetic */ v5 f135179a;

    public u5(v5 v5Var) {
        this.f135179a = v5Var;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) throws JSONException {
        kotlin.jvm.internal.o.g(result, "result");
        vs3 vs3Var = result.f88509f;
        HashMap map = new HashMap();
        Object[] objArr = new Object[2];
        objArr[0] = result.f88508e;
        objArr[1] = vs3Var != null ? Integer.valueOf(vs3Var.f412794d) : null;
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiWebTransfer", "webTransfer errMsg: %s, response: %s", objArr);
        ((vk1.m) ((sj1.y) rg0.j1.s(sj1.y.class))).a(map, result);
        v5 v5Var = this.f135179a;
        if (vs3Var == null) {
            v5Var.f134947f.a("webTransfer: fail");
            return;
        }
        map.put("errCode", Integer.valueOf(vs3Var.f412794d));
        String str = vs3Var.f412796f;
        if (str == null) {
            str = "";
        }
        map.put("respJson", str);
        LinkedList<km3> header = vs3Var.f412797g;
        kotlin.jvm.internal.o.f(header, "header");
        if (!header.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            kotlin.jvm.internal.o.f(header, "header");
            for (km3 km3Var : header) {
                String str2 = km3Var.f403255d;
                if (!(str2 == null || str2.length() == 0)) {
                    jSONObject.put(km3Var.f403255d, km3Var.f403256e);
                }
            }
            map.put("header", jSONObject);
        }
        if (vs3Var.f412794d == 0) {
            v5Var.f134947f.c(map);
        } else {
            v5Var.f134947f.a("webTransfer: fail");
        }
    }
}
