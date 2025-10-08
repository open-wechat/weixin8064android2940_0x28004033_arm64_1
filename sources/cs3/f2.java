package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class f2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strA = fs3.h.a(env.b());
        String strOptString = data.optString("phoneNumber");
        long jOptLong = data.optLong("appointmentId");
        int iOptInt = data.optInt("opType");
        if (jOptLong <= 0 || iOptInt > 2 || iOptInt < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.Appointment", "the op type is invalid or appointmentId is 0", null);
            b(g("the appointmentId is 0"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
            return;
        }
        if (f()) {
            kotlin.jvm.internal.o.d(strOptString);
            p(strA, jOptLong, iOptInt, strOptString, new c2(this));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("uxInfo", strA);
            bundle.putString("phone", strOptString);
            bundle.putInt("opType", iOptInt);
            bundle.putLong("appointmentId", jOptLong);
            i(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
        q(com.tencent.mm.sdk.platformtools.c2.f(bundle, "error", -1), com.tencent.mm.sdk.platformtools.c2.f(bundle, "opType", -1), com.tencent.mm.sdk.platformtools.c2.f(bundle, "status", -1));
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "uxInfo");
        String str = strK == null ? "" : strK;
        long jH = com.tencent.mm.sdk.platformtools.c2.h(bundle, "appointmentId", 0L);
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "phone");
        p(str, jH, com.tencent.mm.sdk.platformtools.c2.f(bundle, "opType", 0), strK2 == null ? "" : strK2, new e2(bVar));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
        return null;
    }

    public final void p(String str, long j16, int i16, String str2, di5.q qVar) {
        SnsMethodCalculate.markStartTimeMs("makeAppointment", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
        rg0.j1.n().f345592b.g(new ot3.o(str, j16, i16, str2));
        rg0.j1.n().f345592b.a(5159, new d2(qVar, i16));
        SnsMethodCalculate.markEndTimeMs("makeAppointment", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
    }

    public final void q(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("toJs", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
        if (i16 == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i18);
            jSONObject.put("opType", i17);
            m(jSONObject);
            b(jSONObject);
        } else {
            b(bs3.d.k(this, -1, "make appointment failed!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("toJs", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment");
    }
}
