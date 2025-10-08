package cs3;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenProfileUI");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(d4.COL_USERNAME);
        boolean zOptBoolean = data.optBoolean("openVideoTab");
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ProfileUI", "the username is invalid", null);
            b(g("the username is invalid"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenProfileUI");
            return;
        }
        int iL = env.b().l();
        Activity activityA = env.a();
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ProfileUI", "the activity is null", null);
            b(g("the activity is null"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenProfileUI");
            return;
        }
        SnsAdClick snsAdClick = new SnsAdClick();
        snsAdClick.f67323g = 101;
        int i16 = iL == 0 ? 6 : 1;
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strOptString);
        intent.putExtra("KSnsAdTag", snsAdClick);
        intent.putExtra("Contact_Scene", 181);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", i16);
        if (zOptBoolean) {
            intent.putExtra("biz_profile_tab_type", 1);
        }
        oq4.l.j(activityA, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        activityA.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenProfileUI");
    }
}
