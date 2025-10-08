package ft3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b f233564d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.o f233565e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, com.tencent.mm.plugin.lite.api.o oVar) {
        super(1);
        this.f233564d = bVar;
        this.f233565e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase$invoke$env$1");
        JSONObject it = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase$invoke$env$1");
        kotlin.jvm.internal.o.g(it, "it");
        int iOptInt = it.optInt("errCode", -1);
        String strOptString = it.optString("errMsg");
        if (strOptString == null) {
            strOptString = "";
        }
        com.tencent.mm.plugin.lite.api.o invokeCallback = this.f233565e;
        b bVar = this.f233564d;
        if (iOptInt == 0) {
            kotlin.jvm.internal.o.f(invokeCallback, "$invokeCallback");
            SnsMethodCalculate.markStartTimeMs("access$success", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            try {
                invokeCallback.d(it, false);
            } catch (Throwable th6) {
                m2.e("SnsAdJs.ApiBase", "callback has something wrong " + th6.getMessage(), null);
            }
            SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            SnsMethodCalculate.markEndTimeMs("access$success", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        } else {
            kotlin.jvm.internal.o.f(invokeCallback, "$invokeCallback");
            SnsMethodCalculate.markStartTimeMs("access$fail", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            bVar.y(invokeCallback, strOptString);
            SnsMethodCalculate.markEndTimeMs("access$fail", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase$invoke$env$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase$invoke$env$1");
        return f0Var;
    }
}
