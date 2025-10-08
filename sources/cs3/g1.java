package cs3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenWebView");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("url", "");
        int iOptInt = data.optInt("jumpAnimationType", 0);
        boolean zOptBoolean = data.optBoolean("openInHalfScreen", false);
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenWebView", "the web view url is empty!!!", null);
            b(g("the url is empty!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenWebView");
            return;
        }
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenWebView", "the activity is null", null);
            b(g("the activity is null!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenWebView");
            return;
        }
        long jF1 = x8.F1(env.b().j(), 0L);
        if (zOptBoolean && env.b().s()) {
            ((rd5.t0) rd5.t0.f344539d).B(new f1(env, strOptString, jF1));
        } else {
            bv3.a0.b(env.a(), strOptString, env.b(), env.b().l(), jF1, "", true);
            if (iOptInt == 1) {
                env.a().overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
            } else {
                env.a().overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
            }
        }
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenWebView");
    }
}
