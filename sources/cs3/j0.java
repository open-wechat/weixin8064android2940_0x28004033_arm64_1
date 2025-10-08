package cs3;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class j0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.LaunchApp");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("deeplink");
        String strOptString2 = data.optString("pkg");
        String strOptString3 = data.optString("appId", "");
        String strOptString4 = data.optString("appName", "");
        boolean zOptBoolean = data.optBoolean("prompt", false);
        if (strOptString2 == null || strOptString2.length() == 0) {
            if (strOptString == null || strOptString.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.LaunchApp", "the pkg name and deeplink are all empty!!", null);
                b(g("the pkg name and deeplink are all empty!!"));
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.LaunchApp");
                return;
            }
        }
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.LaunchApp", "activity is null!!", null);
            b(g("activity is null!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.LaunchApp");
            return;
        }
        String strA = fs3.h.a(env.b());
        String strA2 = env.b().a();
        env.b().j();
        int i16 = zOptBoolean ? 0 : 2;
        String strJ = env.b().j();
        String strC = env.b().c();
        String str = strC == null ? "" : strC;
        String strM = env.b().m();
        String str2 = strM == null ? "" : strM;
        String strQ = env.b().q();
        mt3.o0 o0Var = new mt3.o0(strJ, strA, strA2, 1, str, str2, strQ == null ? "" : strQ);
        if (TextUtils.isEmpty(strOptString2)) {
            if (!TextUtils.isEmpty(strOptString)) {
                List listW1 = x8.w1(com.tencent.mm.sdk.platformtools.a3.f181960a, new Intent("android.intent.action.VIEW", Uri.parse(strOptString)));
                if (listW1 == null || listW1.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.LaunchApp", "the app is not installed!", null);
                    b(bs3.d.k(this, -1, "the app is not installed!!!", null, 4, null));
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.LaunchApp");
                    return;
                } else {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strOptString2 = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                }
            }
        } else if (zc1.b.a(com.tencent.mm.sdk.platformtools.a3.f181960a, strOptString2) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.LaunchApp", "the app is not installed!", null);
            b(bs3.d.k(this, -1, "the app is not installed!!!", null, 4, null));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.LaunchApp");
            return;
        }
        if (pw3.l0.f0(env.a(), strOptString3, strOptString2, strOptString4, strOptString, i16, o0Var)) {
            b(l());
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.LaunchApp", "launch app failed!!! pkg is " + strOptString2 + ", deeplink is " + strOptString, null);
            b(bs3.d.k(this, -1, "launch app failed!!! pkg is " + strOptString2 + ", deeplink is " + strOptString, null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.LaunchApp");
    }
}
