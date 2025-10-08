package cs3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenLocationPage");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        double dOptDouble = data.optDouble("slat");
        double dOptDouble2 = data.optDouble("slong");
        int iOptInt = data.optInt("scale");
        String strOptString = data.optString("poiname", "");
        String strOptString2 = data.optString(oa.b.LOCATION, "");
        if (Math.abs(dOptDouble) > 90.0d || Math.abs(dOptDouble2) > 180.0d) {
            com.tencent.mm.sdk.platformtools.m2.e("", "the slat is " + dOptDouble + " , the slong is " + dOptDouble2, null);
            b(g("the slat or slong is invalid!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenLocationPage");
            return;
        }
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("", "the activity is null", null);
            b(g("the activity is null"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenLocationPage");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 1);
        intent.putExtra("kwebmap_slat", dOptDouble);
        intent.putExtra("kwebmap_lng", dOptDouble2);
        intent.putExtra("kwebmap_scale", iOptInt);
        intent.putExtra("kPoiName", strOptString);
        intent.putExtra("Kwebmap_locaion", strOptString2);
        oq4.l.n(env.a(), oa.b.LOCATION, ".ui.RedirectUI", intent, 2002);
        Activity activityA = env.a();
        if (activityA != null) {
            activityA.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        }
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenLocationPage");
    }
}
