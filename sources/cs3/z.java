package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class z extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvasExtra");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("canvasKey");
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.VangoghCanvasExtra", "the canvas key is empty, please check it!!!", null);
            b(g("the canvas key is empty!!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvasExtra");
            return;
        }
        qs3.j jVar = qs3.j.f339563a;
        kotlin.jvm.internal.o.d(strOptString);
        if (!qs3.j.i(jVar.c(strOptString))) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.VangoghCanvasExtra", "the canvas key has no vangogh element, canvas key is ".concat(strOptString), null);
            b(g("the canvas key has no vangogh element"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvasExtra");
            return;
        }
        String strP = env.b().p();
        if (strP == null) {
            strP = "";
        }
        String strF = env.b().f();
        if (strF == null) {
            strF = "";
        }
        String strB = env.b().b();
        String str = strB != null ? strB : "";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", strP);
        jSONObject.put("rewardCommInfo", strF);
        jSONObject.put("rewardParams", str);
        m(jSONObject);
        b(jSONObject);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvasExtra");
    }
}
