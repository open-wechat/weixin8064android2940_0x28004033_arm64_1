package rx3;

import android.content.Context;
import com.tencent.mm.autogen.events.SnsAdShowFloatCompEvent;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.md;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.fv;
import java.util.LinkedHashMap;
import nx3.n0;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public final class j implements e {

    /* renamed from: a */
    public static final j f350621a = new j();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rx3.e
    public void a(JSONObject paramsJson, Context context, di5.p jsCallback) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("process", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.FloatCompJsApi");
        kotlin.jvm.internal.o.g(paramsJson, "paramsJson");
        kotlin.jvm.internal.o.g(jsCallback, "jsCallback");
        SnsAdShowFloatCompEvent snsAdShowFloatCompEvent = new SnsAdShowFloatCompEvent();
        int i16 = !kotlin.jvm.internal.o.b(paramsJson.optString("action"), "show") ? 1 : 0;
        fv fvVar = snsAdShowFloatCompEvent.f52139g;
        if (fvVar != null) {
            fvVar.f212865a = i16;
        }
        if (fvVar != null) {
            fvVar.f212866b = context;
        }
        if (context instanceof md) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) ((md) context);
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            n0 n0VarR7 = snsAdNativeLandingPagesUI.r7();
            SnsMethodCalculate.markEndTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", n0VarR7.j());
            jSONObject.put("uxinfo", n0VarR7.o());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, n0VarR7.l());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", i16 != 0 ? "hide" : "show");
            jSONObject2.put("result", oa.b.SUCCESS);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            l0.a("sns_ad_h5_js_control_float_component", string);
        }
        snsAdShowFloatCompEvent.e();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ret", "0");
        linkedHashMap.put("err_msg", "ok");
        jsCallback.invoke("ok", linkedHashMap);
        SnsMethodCalculate.markEndTimeMs("process", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.FloatCompJsApi");
    }
}
