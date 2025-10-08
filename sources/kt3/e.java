package kt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;
import l23.x;

/* loaded from: classes4.dex */
public abstract class e extends d0 {
    @Override // l23.d0
    public final a0 q(a0 data) {
        a0 a0VarI;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedBase");
        o.g(data, "data");
        m2.j("SnsAdMB.JsApi", "the jsapi " + f() + " is called", null);
        SnsMethodCalculate.markStartTimeMs("shouldNeedActivity", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedBase");
        SnsMethodCalculate.markEndTimeMs("shouldNeedActivity", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedBase");
        l23.e eVar = this.f295323a;
        if (eVar == null || eVar.B() == null) {
            m2.s("SnsAdMB.JsApi", "the activity is null", null);
            a0 a0VarI2 = i(x.f295370d);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedBase");
            return a0VarI2;
        }
        try {
            a0VarI = r(data);
            m2.j("SnsAdMB.JsApi", "the jsapi " + f() + " end, result is " + a0VarI, null);
        } catch (Exception e16) {
            m2.j("SnsAdMB.JsApi", "there is something exception: " + e16.getMessage(), null);
            SnsMethodCalculate.markStartTimeMs("getERROR_EXCEPTION", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBErrorCodeSnsAd");
            SnsMethodCalculate.markEndTimeMs("getERROR_EXCEPTION", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBErrorCodeSnsAd");
            a0VarI = i(a.f294016a);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedBase");
        return a0VarI;
    }

    public abstract a0 r(a0 a0Var);
}
