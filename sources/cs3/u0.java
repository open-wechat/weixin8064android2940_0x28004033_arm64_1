package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Activity f205850d;

    /* renamed from: e */
    public final /* synthetic */ String f205851e;

    /* renamed from: f */
    public final /* synthetic */ w0 f205852f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Activity activity, String str, w0 w0Var) {
        super(1);
        this.f205850d = activity;
        this.f205851e = str;
        this.f205852f = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat$doAction$1");
        String it = (String) obj;
        w0 w0Var = this.f205852f;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat$doAction$1");
        kotlin.jvm.internal.o.g(it, "it");
        try {
            bu3.u.f18155a.b(this.f205850d, it, this.f205851e, 10, false);
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
            JSONObject jSONObjectL = w0Var.l();
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
            w0Var.b(jSONObjectL);
        } catch (Throwable th6) {
            w0Var.b(w0Var.g("there is something error: " + th6.getMessage()));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat$doAction$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat$doAction$1");
        return f0Var;
    }
}
