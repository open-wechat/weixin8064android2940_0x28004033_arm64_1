package com.tencent.mm.advertise.impl.jsapi;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import l23.a0;
import oh5.f0;
import org.json.JSONException;
import q90.f5;
import r90.p3;
import r90.q3;
import r90.w4;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f50527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f50528e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a0 a0Var, o oVar) {
        super(0);
        this.f50527d = a0Var;
        this.f50528e = oVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        HashMap map = new HashMap();
        ((q90.g) ((q3) n0.c(q3.class))).fa();
        map.put("imei", "");
        ((q90.e) ((p3) n0.c(p3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("isReportOAID", "com.tencent.mm.feature.sns.AdDeviceIdSwitchHelperService");
        boolean zB = yq3.a.b();
        SnsMethodCalculate.markEndTimeMs("isReportOAID", "com.tencent.mm.feature.sns.AdDeviceIdSwitchHelperService");
        if (zB) {
            String strQ8 = ((q90.g) ((q3) n0.c(q3.class))).q8();
            kotlin.jvm.internal.o.d(strQ8);
            map.put("oaid", strQ8);
        }
        a0 a0Var = this.f50527d;
        if (a0Var.has("waidPkg")) {
            String strOptString = a0Var.optString("waidPkg");
            m2.j("MicroMsg.MBJsApiGetAdIdInfo", "waidPkg=" + strOptString, null);
            ((f5) ((w4) n0.c(w4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getAppWaid", "com.tencent.mm.feature.sns.WaidHelperService");
            String strD = d14.c.d(strOptString);
            SnsMethodCalculate.markEndTimeMs("getAppWaid", "com.tencent.mm.feature.sns.WaidHelperService");
            kotlin.jvm.internal.o.f(strD, "getAppWaid(...)");
            map.put("waid", strD);
        } else {
            m2.s("MicroMsg.MBJsApiGetAdIdInfo", "no waidPkg param", null);
        }
        map.put("devIdInfo", ((q90.g) ((q3) n0.c(q3.class))).da());
        o oVar = this.f50528e;
        di5.l lVarR = oVar.r();
        a0 a0Var2 = new a0(map);
        oVar.m(a0Var2);
        lVarR.invoke(a0Var2);
        return f0.f319900a;
    }
}
