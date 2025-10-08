package cs3;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenAuthManagementUI");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenAuthManagementUI", "activity is null!!", null);
            b(g("activity is null!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenAuthManagementUI");
            return;
        }
        qs3.l lVarB = env.b();
        Intent intent = new Intent();
        intent.putExtra("sns_landig_pages_from_source", lVarB.l());
        intent.putExtra("sns_landing_pages_ux_info", fs3.h.a(lVarB));
        String strJ = lVarB.j();
        if (!(strJ == null || strJ.length() == 0)) {
            intent.putExtra("sns_landing_pages_rawSnsId", lVarB.j());
        }
        oq4.l.j(env.a(), "sns", ".ui.SnsAdLBSAuthManagerUI", intent, null);
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenAuthManagementUI");
    }
}
