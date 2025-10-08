package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q1 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ r1 f205822a;

    public q1(r1 r1Var) {
        this.f205822a = r1Var;
    }

    @Override // fr3.b
    public final void a(String str, int i16, int i17, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState$doAction$1");
        r1 r1Var = this.f205822a;
        if (i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.QueryFinderLivingState", "the living state error is " + i17, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("livingError", i17);
            r1Var.b(r1Var.j(600010, "query finder living state failed", jSONObject));
        } else if (obj instanceof Integer) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.QueryFinderLivingState", "the living state is " + obj, null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isLiving", kotlin.jvm.internal.o.b(obj, 770));
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState");
            r1Var.m(jSONObject2);
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState");
            r1Var.b(jSONObject2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.QueryFinderLivingState", "the living state is not integer!", null);
            r1 r1Var2 = this.f205822a;
            r1Var2.b(bs3.d.k(r1Var2, 600010, "the living state is not integer!", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingState$doAction$1");
    }
}
