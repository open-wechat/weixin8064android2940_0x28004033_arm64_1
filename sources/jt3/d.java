package jt3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import l23.a0;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class d extends kt3.e {
    @Override // l23.c0
    public String f() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetScreenSizeSync");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetScreenSizeSync");
        return "getScreenSizeSync";
    }

    @Override // kt3.e
    public a0 r(a0 data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetScreenSizeSync");
        kotlin.jvm.internal.o.g(data, "data");
        l23.e eVar = this.f295323a;
        Activity activityB = eVar != null ? eVar.B() : null;
        if (activityB == null) {
            m2.e("SnsAdMB.JsApi", "activity is null", null);
            a0 a0VarJ = j(l23.x.f295370d, ": activity is null");
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetScreenSizeSync");
            return a0VarJ;
        }
        a0 a0Var = new a0();
        int[] iArrC = ka.c(activityB);
        a0Var.put("screenWidth", iArrC[0]);
        a0Var.put("screenHeight", iArrC[1]);
        if (oj.u(activityB, false)) {
            a0Var.put("cutout", oj.p(activityB));
        } else {
            a0Var.put("cutout", 0);
        }
        a0Var.put("navigationBar", oj.j(activityB));
        m(a0Var);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetScreenSizeSync");
        return a0Var;
    }
}
