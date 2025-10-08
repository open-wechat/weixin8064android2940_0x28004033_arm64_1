package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;
import wq4.g70;
import wq4.h70;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class w0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("customerServiceUrl");
        if (strOptString == null) {
            strOptString = "";
        }
        String strA = fs3.h.a(env.b());
        if (strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.CustomerService", "the jump url is empty!!!", null);
            b(g("the jump url is empty!!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
            return;
        }
        Activity activityA = env.a();
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.CustomerService", "the context is null!", null);
            b(g("the context is null!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
            return;
        }
        u0 u0Var = new u0(activityA, strA, this);
        SnsMethodCalculate.markStartTimeMs("requestSignedUrl", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
        g70 g70Var = new g70();
        g70Var.f399666e = strA;
        g70Var.f399665d = strOptString;
        g70Var.f399667f = 1;
        ot3.h.a(g70Var, 2634, "/cgi-bin/mmoc-bin/adplayinfo/customer_service_sign", new v0(strOptString, u0Var), (yf5) h70.class.newInstance(), false);
        SnsMethodCalculate.markEndTimeMs("requestSignedUrl", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenCustomerServiceChat");
    }
}
