package gs3;

import com.tencent.mm.plugin.sns.model.t;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nx3.n0;
import org.json.JSONObject;
import qu3.s;
import rx3.k;
import uq3.x;

/* loaded from: classes4.dex */
public final class c implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f255598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f255599b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f255600c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f255601d;

    public c(k kVar, String str, n0 n0Var, x xVar) {
        this.f255598a = kVar;
        this.f255599b = str;
        this.f255600c = n0Var;
        this.f255601d = xVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        String str;
        n0 n0Var = this.f255600c;
        String str2 = this.f255599b;
        k kVar = this.f255598a;
        e eVar = e.f255604a;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opFinderFollow$1");
        try {
            m2.j("OpFinderJsapiHandler", "opFinderFollow, ret=" + obj, null);
            str = obj instanceof String ? (String) obj : null;
        } catch (Throwable th6) {
            m2.e("OpFinderJsapiHandler", "opFinderFollow, exp=" + th6, null);
            e.a(eVar, kVar, str2, -1, "follow failed");
        }
        if (str == null || str.length() == 0) {
            e.a(eVar, kVar, str2, -1, "follow failed");
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opFinderFollow$1");
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strJ = n0Var.j();
        String strO = n0Var.o();
        String strA = n0Var.a();
        boolean zOptBoolean = jSONObject.optBoolean("followRet");
        x xVar = this.f255601d;
        if (zOptBoolean) {
            s.b(strJ, strO, strA, xVar.f375046a, 0, 3);
            e.a(eVar, kVar, str2, 0, "ok");
        } else {
            s.b(strJ, strO, strA, xVar.f375046a, 1, 3);
            e.a(eVar, kVar, str2, -1, "follow failed");
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opFinderFollow$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opFinderFollow$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler$opFinderFollow$1");
    }
}
