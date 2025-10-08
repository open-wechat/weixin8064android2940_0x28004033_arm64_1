package com.tencent.mm.advertise.impl.jsapi;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import dj.k0;
import java.util.List;
import l23.a0;
import l23.b0;
import l23.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes.dex */
public final class t extends b0 {
    @Override // l23.c0
    public String f() {
        return com.tencent.mm.plugin.appbrand.ad.jsapi.r.NAME;
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("slotid");
        String instanceName = e().f302069a;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        String strO0 = n0.o0(instanceName, "-", instanceName);
        if (x8.K0(strOptString)) {
            r().invoke(i(x.f295370d));
        }
        if (x8.K0(strO0)) {
            m2.e("MicroMsg.MBJsApiGetAdPushMsg", "bizName null", null);
        }
        dj.m mVar = (dj.m) bv4.n0.c(dj.m.class);
        kotlin.jvm.internal.o.d(strOptString);
        ((k0) mVar).getClass();
        List<oj.a> listA = oj.n.f320210a.a(strO0, strOptString);
        JSONArray jSONArray = new JSONArray();
        for (oj.a info : listA) {
            kotlin.jvm.internal.o.g(info, "info");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("opcode", info.G0());
            jSONObject.put("aid", info.y0());
            jSONObject.put("slotid", info.E0());
            jSONObject.put("op_time", info.D0());
            jSONObject.put("traceid", info.F0());
            jSONArray.put(jSONObject);
        }
        di5.l lVarR = r();
        a0 a0Var = new a0();
        a0Var.put("msgData", jSONArray);
        m(a0Var);
        lVarR.invoke(a0Var);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new MBJsApiGetAdPushMsg$RequestType(strOptString, strO0), q.class, new s(this));
    }
}
