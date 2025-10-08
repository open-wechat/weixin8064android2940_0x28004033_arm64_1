package cs3;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.vf;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("requestIcon", "");
        String strOptString2 = data.optString("requestName", "");
        kotlin.jvm.internal.o.d(strOptString);
        if (!(strOptString.length() == 0)) {
            kotlin.jvm.internal.o.d(strOptString2);
            if (!(strOptString2.length() == 0)) {
                Activity activityA = env.a();
                if (!(activityA instanceof FragmentActivity)) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.RequestPhoneNumber", "the activity is null or not fragmentActivity!!", null);
                    b(g("the activity is or not fragmentActivity!!"));
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber");
                    return;
                } else {
                    String phoneNumber = AdLandingPagesProxy.getInstance().getPhoneNumber();
                    String str = phoneNumber == null ? "" : phoneNumber;
                    String strA = vf.a(str);
                    ((rd5.t0) rd5.t0.f344539d).B(new h2(activityA, strA == null ? "" : strA, strOptString2, strOptString, this, str));
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber");
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.RequestPhoneNumber", "the request icon or request name is empty!!", null);
        b(g("the request icon or request name is empty!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber");
    }
}
