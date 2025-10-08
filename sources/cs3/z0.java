package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class z0 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ a1 f205870a;

    public z0(a1 a1Var) {
        this.f205870a = a1Var;
    }

    @Override // fr3.b
    public final void a(String str, int i16, int i17, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI$doAction$1");
        a1 a1Var = this.f205870a;
        if (i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.OpenFinderLiveUI", "to finder live ui success", null);
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
            JSONObject jSONObjectL = a1Var.l();
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
            a1Var.b(jSONObjectL);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.OpenFinderLiveUI", "to finder live ui failed, error is " + i17, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("livingError", i17);
            a1Var.b(a1Var.j(600013, "open finder living ui failed", jSONObject));
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI$doAction$1");
    }
}
