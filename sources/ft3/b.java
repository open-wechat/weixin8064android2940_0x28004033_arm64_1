package ft3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lft3/b;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class b extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        Object[] objArr;
        boolean zB;
        qs3.l lVar;
        Activity activity;
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        com.tencent.mm.plugin.lite.api.o oVar = this.f134947f;
        if (oVar == null) {
            m2.e("SnsAdJs.ApiBase", "the the invoke callback is null!!!!", null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            return;
        }
        qc.c cVar = oVar.f134944a;
        if (cVar == null) {
            m2.e("SnsAdJs.ApiBase", "the real callback is null!!!!", null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            return;
        }
        if (jSONObject == null) {
            m2.e("SnsAdJs.ApiBase", "the data is null!", null);
            y(oVar, "the data is null!");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            return;
        }
        try {
            ht3.a aVar = ht3.a.f264810a;
            SnsMethodCalculate.markStartTimeMs("isAdLiteApp", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
            if (str == null) {
                SnsMethodCalculate.markEndTimeMs("isAdLiteApp", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
                zB = false;
            } else {
                zB = kotlin.jvm.internal.o.b("wxalite0c45e912005759856ea55eb382e8c509", str);
                SnsMethodCalculate.markEndTimeMs("isAdLiteApp", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
            }
        } catch (Throwable th6) {
            objArr = null;
            m2.e("SnsAdJs.ApiBase", "there is something wrong when execute jsapi: " + th6.getMessage(), null);
            y(oVar, "there is an exception!!");
        }
        if (!zB) {
            m2.e("SnsAdJs.ApiBase", "the app id is not for ad, please check it!!!", null);
            y(oVar, "the app id is not for ad");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            return;
        }
        m2.j("SnsAdJs.ApiBase", "the JsApi " + z() + " is going to called", null);
        long j16 = cVar.f335423a;
        SnsMethodCalculate.markStartTimeMs("getJsApi", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        Map map = bs3.c.f17737a;
        String name = z();
        SnsMethodCalculate.markStartTimeMs("jsApi", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.NamedJsApi");
        kotlin.jvm.internal.o.g(name, "name");
        bs3.d dVar = (bs3.d) ((LinkedHashMap) bs3.c.f17737a).get(name);
        SnsMethodCalculate.markEndTimeMs("jsApi", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.NamedJsApi");
        bs3.d dVar2 = dVar != null ? (bs3.d) dVar.getClass().newInstance() : null;
        SnsMethodCalculate.markEndTimeMs("getJsApi", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        if (c() instanceof DynamicCanvasPageUI) {
            Context contextC = c();
            kotlin.jvm.internal.o.e(contextC, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
            lVar = ((DynamicCanvasPageUI) contextC).v4();
        } else if (c() instanceof qs3.x) {
            Object objC = c();
            kotlin.jvm.internal.o.e(objC, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ad.landingpage.dynamic.IVangoghPageParameter");
            lVar = ((qs3.x) objC).v4();
        } else {
            lVar = new qs3.l();
        }
        qs3.l lVar2 = lVar;
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        Context contextC2 = c();
        if (contextC2 == null) {
            m2.s("SnsAdJs.ApiBase", "the context is null!", null);
            SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            activity = null;
        } else if (contextC2 instanceof Activity) {
            activity = (Activity) contextC2;
            SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        } else {
            m2.s("SnsAdJs.ApiBase", "the context is not Activity", null);
            SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
            activity = null;
        }
        bs3.b bVar = new bs3.b(activity, lVar2, true, new a(this, oVar), new z0(j16));
        if (dVar2 != null) {
            dVar2.e(bVar, jSONObject);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            y(oVar, "the js api [" + z() + "] doesn't exist");
        }
        objArr = null;
        m2.j("SnsAdJs.ApiBase", "the JsApi " + z() + " end!", objArr);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
    }

    public final void y(com.tencent.mm.plugin.lite.api.o oVar, String str) {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
        try {
            oVar.a(str);
        } catch (Throwable th6) {
            m2.e("SnsAdJs.ApiBase", "callback has something wrong " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppJsApiAdBase");
    }

    public abstract String z();
}
