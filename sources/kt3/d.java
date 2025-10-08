package kt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;
import oh5.f0;
import qs3.l;

/* loaded from: classes4.dex */
public abstract class d extends b0 {
    @Override // l23.b0
    public void s(a0 data) {
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
        o.g(data, "data");
        m2.j("SnsAdMB.JsApi", "the async jsapi " + f() + " is called", null);
        Map map = bs3.c.f17737a;
        String name = f();
        SnsMethodCalculate.markStartTimeMs("jsApi", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.NamedJsApi");
        o.g(name, "name");
        bs3.d dVar = (bs3.d) ((LinkedHashMap) bs3.c.f17737a).get(name);
        SnsMethodCalculate.markEndTimeMs("jsApi", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.NamedJsApi");
        if (dVar != null) {
            l23.e eVar = this.f295323a;
            dVar.e(new bs3.b(eVar != null ? eVar.B() : null, new l(), true, new b(this), new c(this)), data);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            SnsMethodCalculate.markStartTimeMs("shouldNeedActivity", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
            SnsMethodCalculate.markEndTimeMs("shouldNeedActivity", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
            m2.j("SnsAdMB.JsApi", "the async jsapi need activity", null);
            l23.e eVar2 = this.f295323a;
            if (eVar2 == null || eVar2.B() == null) {
                m2.e("SnsAdMB.JsApi", "the async jsapi need activity, but the activity is null", null);
                t(j(x.f295370d, "the activity is null, please check it!"));
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
                return;
            }
            try {
                u(data);
            } catch (Throwable th6) {
                m2.s("SnsAdMB.JsApi", "there is something exception: " + th6.getMessage(), null);
                SnsMethodCalculate.markStartTimeMs("getERROR_EXCEPTION", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBErrorCodeSnsAd");
                SnsMethodCalculate.markEndTimeMs("getERROR_EXCEPTION", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBErrorCodeSnsAd");
                t(j(a.f294016a, "there is something exception: " + th6.getMessage()));
            }
        }
        m2.j("SnsAdMB.JsApi", "the async jsapi " + f() + " end", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
    }

    public final void t(a0 data) {
        SnsMethodCalculate.markStartTimeMs("backToJs", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
        o.g(data, "data");
        try {
            r().invoke(data);
        } catch (Throwable th6) {
            m2.e("SnsAdMB.JsApi", "call back to js has an exception, " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("backToJs", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
    }

    public void u(a0 data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
        o.g(data, "data");
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase");
    }
}
