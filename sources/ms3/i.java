package ms3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes4.dex */
public final class i implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiLiteAppFormAction");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("actionData");
        if (strOptString == null || strOptString.length() == 0) {
            jsApiContext.a("data is empty", c1.k(new oh5.l("ret", "-1"), new oh5.l("err_msg", "the context is invalid!!!")));
            g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 60);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiLiteAppFormAction");
            return;
        }
        ls3.a aVarD = jsApiContext.d();
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l("event", "onFormWebviewPerformAction");
        JSONObject jSONObject = new JSONObject();
        String strA = jsApiContext.d().a();
        if (strA == null) {
            strA = "";
        }
        jSONObject.put("componentId", strA);
        String strB = jsApiContext.b();
        jSONObject.put("callbackId", strB != null ? strB : "");
        jSONObject.put("actionData", strOptString);
        lVarArr[1] = new oh5.l("params", jSONObject.toString());
        aVarD.c(c1.k(lVarArr));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiLiteAppFormAction");
    }
}
