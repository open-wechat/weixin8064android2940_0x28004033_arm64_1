package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a0 implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiUpdateContentHeight");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        int iOptInt = data.optInt("height");
        String strA = jsApiContext.d().a();
        m2.j("SnsAdForm.UpdateHeight", "the input height is " + iOptInt + ", form id is " + strA, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("height", iOptInt);
        jSONObject.put("componentId", strA);
        ls3.a aVarD = jsApiContext.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event", "onEventFormHeight");
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        linkedHashMap.put("params", string);
        aVarD.c(linkedHashMap);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiUpdateContentHeight");
    }
}
