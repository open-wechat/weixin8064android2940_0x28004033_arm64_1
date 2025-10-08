package p61;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.e3;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Parameter;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Result;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiGetRecentUsageList$Companion$Parameter f324577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f324578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f324579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(JsApiGetRecentUsageList$Companion$Parameter jsApiGetRecentUsageList$Companion$Parameter, com.tencent.mm.ipcinvoker.r rVar, f fVar) {
        super(1);
        this.f324577d = jsApiGetRecentUsageList$Companion$Parameter;
        this.f324578e = rVar;
        this.f324579f = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        e3 e3Var = h9.Na().f72027f;
        JsApiGetRecentUsageList$Companion$Parameter jsApiGetRecentUsageList$Companion$Parameter = this.f324577d;
        ArrayList<AppBrandRecentTaskInfo> arrayListA = e3Var.a(jLongValue, jsApiGetRecentUsageList$Companion$Parameter.f77987d);
        JSONArray jSONArray = new JSONArray();
        m2.j("MicroMsg.JsApiGetRecentUsageList", "lastUpdateTime=" + jLongValue + "  requestId=" + jsApiGetRecentUsageList$Companion$Parameter.f77989f + " count=" + jsApiGetRecentUsageList$Companion$Parameter.f77987d, null);
        for (AppBrandRecentTaskInfo appBrandRecentTaskInfo : arrayListA) {
            String str = z.f182616a;
            kotlin.jvm.internal.o.d(appBrandRecentTaskInfo);
            this.f324579f.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userName", appBrandRecentTaskInfo.f71954d);
            jSONObject.put("appName", appBrandRecentTaskInfo.f71949x);
            jSONObject.put("appId", appBrandRecentTaskInfo.f71955e);
            jSONObject.put("shortNickname", appBrandRecentTaskInfo.f71960m);
            jSONObject.put("appIcon", appBrandRecentTaskInfo.f71950y);
            jSONObject.put("appServiceType", appBrandRecentTaskInfo.f71951z);
            jSONObject.put("appVersion", appBrandRecentTaskInfo.f71957g);
            jSONObject.put("runningFlag", appBrandRecentTaskInfo.f71963p);
            jSONObject.put("cannotAddStarWxaUtil", appBrandRecentTaskInfo.f71964q);
            jSONObject.put("starApp", appBrandRecentTaskInfo.B);
            jSONObject.put("debugType", appBrandRecentTaskInfo.A);
            jSONObject.put(d4.COL_UPDATETIME, appBrandRecentTaskInfo.C);
            jSONObject.put("runInThirdPartyAppRecently", appBrandRecentTaskInfo.f71965r);
            jSONObject.put("thirdPartyAppUsingDesc", appBrandRecentTaskInfo.f71966s);
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.relievedbuy, 0) == 1) {
                jSONObject.put("showRelievedBuyFlag", appBrandRecentTaskInfo.D);
            }
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_appbrand_show_official_flag, 0) == 1) {
                jSONObject.put("showOfficialFlag", appBrandRecentTaskInfo.G);
            }
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f324578e.a(new JsApiGetRecentUsageList$Companion$Result(string, 0, ""));
        return f0.f319900a;
    }
}
