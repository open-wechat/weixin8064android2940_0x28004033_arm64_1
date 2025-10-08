package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiControlFloatComp");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("action");
        if (strOptString == null) {
            strOptString = "";
        }
        String strA = jsApiContext.d().a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("componentId", strA);
        jSONObject.put("action", kotlin.jvm.internal.o.b("show", strOptString) ? "show" : "hide");
        m2.j("SnsAdForm.ControlFloat", "the float comp param is " + jSONObject, null);
        ls3.a aVarD = jsApiContext.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event", "onEventFloatBarVisibility");
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        linkedHashMap.put("params", string);
        aVarD.c(linkedHashMap);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiControlFloatComp");
    }
}
