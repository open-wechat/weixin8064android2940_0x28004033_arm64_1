package gs3;

import com.tencent.mm.plugin.sns.model.t;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import rx3.k;

/* loaded from: classes4.dex */
public final class d implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f255602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f255603b;

    public d(k kVar, String str) {
        this.f255602a = kVar;
        this.f255603b = str;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        String str;
        boolean z16;
        e eVar = e.f255604a;
        k kVar = this.f255602a;
        String str2 = this.f255603b;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opQueryFinderFollowState$1");
        try {
            m2.j("OpFinderJsapiHandler", "opQueryFinderFollowState, ret=" + obj, null);
            str = obj instanceof String ? (String) obj : null;
            z16 = true;
        } catch (Throwable th6) {
            m2.e("OpFinderJsapiHandler", "opQueryFinderFollowState, exp=" + th6, null);
            e.a(eVar, kVar, str2, -1, "query failed");
        }
        if (str == null || str.length() == 0) {
            e.a(eVar, kVar, str2, -1, "query failed");
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opQueryFinderFollowState$1");
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("errCode") != 0) {
            e.a(eVar, kVar, str2, -1, "server failed");
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opQueryFinderFollowState$1");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        int iOptInt = jSONObject.optInt("followFlg");
        if (iOptInt == 2) {
            iOptInt = 0;
        }
        jSONObject2.put("followState", iOptInt);
        jSONObject2.put("friendFollowCount", jSONObject.optInt("followNum"));
        jSONObject2.put("feedCount", jSONObject.optInt("feedNum"));
        HashMap map = new HashMap();
        map.put("ret", 0);
        map.put("err_msg", "ok");
        map.put("result", jSONObject2);
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (!z16 && kVar != null) {
            kVar.e(str2, "retCode", map);
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opQueryFinderFollowState$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opQueryFinderFollowState$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opQueryFinderFollowState$1");
    }
}
