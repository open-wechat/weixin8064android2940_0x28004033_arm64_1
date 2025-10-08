package gs3;

import com.tencent.mm.plugin.sns.model.t;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import oh5.f0;
import oh5.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f255596a;

    public a(l lVar) {
        this.f255596a = lVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper$requestAppointment$1");
        l lVar = this.f255596a;
        if (lVar != null) {
            lVar.invoke(new o(1, -1, -1));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper$requestAppointment$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        JSONObject jSONObject;
        int iOptInt;
        int iD1;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper$requestAppointment$1");
        f0 f0Var = null;
        m2.j("SnsAd.AppointmentHelper", "onCallback, errType=" + i16 + ", errCode=" + i17 + ", data=" + obj, null);
        l lVar = this.f255596a;
        if (i16 != 0 || i17 != 0 || !(obj instanceof String)) {
            if (lVar != null) {
                lVar.invoke(new o(5, -1, -1));
            }
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper$requestAppointment$1");
            return;
        }
        if (lVar != null) {
            String str = (String) obj;
            SnsMethodCalculate.markStartTimeMs("access$parseData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper");
            SnsMethodCalculate.markStartTimeMs("parseData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper");
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                m2.e("SnsAd.AppointmentHelper", "parse result data error", null);
                jSONObject = null;
            }
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("opType", -1);
                iD1 = x8.D1(jSONObject.optString("status"), -1);
                f0Var = f0.f319900a;
            } else {
                iOptInt = -1;
                iD1 = -1;
            }
            int i18 = 1;
            int i19 = f0Var == null ? 1 : 0;
            if (i19 != 0 || (iOptInt != -1 && iD1 != -1)) {
                i18 = i19;
            }
            o oVar = new o(Integer.valueOf(i18), Integer.valueOf(iOptInt), Integer.valueOf(iD1));
            SnsMethodCalculate.markEndTimeMs("parseData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper");
            SnsMethodCalculate.markEndTimeMs("access$parseData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper");
            lVar.invoke(oVar);
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.AppointmentHelper$requestAppointment$1");
    }
}
