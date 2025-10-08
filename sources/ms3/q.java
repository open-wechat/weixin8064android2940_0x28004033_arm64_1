package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestAppointment");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        int iOptInt = data.optInt("opType", -1);
        String strOptString = data.optString("phoneNumber");
        if (strOptString == null) {
            strOptString = "";
        }
        long jOptLong = data.optLong("appointmentId");
        String strA = fs3.h.a(jsApiContext.e());
        gs3.b.f255597a.a(iOptInt, jOptLong, strA, strOptString, new p(jsApiContext));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestAppointment");
    }
}
