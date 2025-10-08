package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class n1 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ p1 f205802a;

    public n1(p1 p1Var) {
        this.f205802a = p1Var;
    }

    @Override // fr3.b
    public final void a(String str, int i16, int i17, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState$doAction$1");
        boolean zB = obj instanceof Integer ? kotlin.jvm.internal.o.b(obj, 513) : false;
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.FinderLivingNotice", "the living notice state is " + zB, null);
        if (i17 == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticed", zB);
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
            p1 p1Var = this.f205802a;
            p1Var.m(jSONObject);
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
            p1Var.b(jSONObject);
        } else {
            p1 p1Var2 = this.f205802a;
            p1Var2.b(bs3.d.k(p1Var2, 600001, "fail: query finder living notice failed: " + i17, null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState$doAction$1");
    }
}
