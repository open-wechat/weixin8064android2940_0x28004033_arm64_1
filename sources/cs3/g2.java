package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f205764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205765e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(i2 i2Var, String str) {
        super(2);
        this.f205764d = i2Var;
        this.f205765e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber$doAction$1$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber$doAction$1$1");
        kotlin.jvm.internal.o.g((Map) obj2, "<anonymous parameter 1>");
        if (zBooleanValue) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phoneNumber", this.f205765e);
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber");
            i2 i2Var = this.f205764d;
            i2Var.m(jSONObject);
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber");
            i2Var.b(jSONObject);
        } else {
            i2 i2Var2 = this.f205764d;
            i2Var2.b(bs3.d.k(i2Var2, -1, "user does not allow requiring phone number", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber$doAction$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber$doAction$1$1");
        return f0Var;
    }
}
