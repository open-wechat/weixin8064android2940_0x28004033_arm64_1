package j61;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.page.JsApiNavigateToWC$LaunchArgs;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f277605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6 f277607f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f277608g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277609h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f277610i;

    public y(a0 a0Var, JSONObject jSONObject, k6 k6Var, String str, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f277605d = a0Var;
        this.f277606e = jSONObject;
        this.f277607f = k6Var;
        this.f277608g = str;
        this.f277609h = yVar;
        this.f277610i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        AppBrandStatObject appBrandStatObject;
        String str2;
        String str3;
        k6 k6Var = this.f277607f;
        int i16 = this.f277610i;
        com.tencent.mm.plugin.appbrand.y yVar = this.f277609h;
        a0 a0Var = this.f277605d;
        try {
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
            Bundle bundleD = a0.D(a0Var, this.f277606e);
            a0Var.getClass();
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
            if (appBrandInitConfigWCA0 == null) {
                appBrandStatObject = null;
            } else {
                appBrandStatObject = appBrandInitConfigWCA0.R1;
                if (appBrandStatObject != null && appBrandStatObject.f82713f == 1038) {
                    m2.j("MicroMsg.JsApiNavigateToWC", "use getLastStatObjectIgnoreFromOtherWeAppBack", null);
                    appBrandStatObject = k6Var.X1;
                }
            }
            String str4 = this.f277608g;
            AppBrandInitConfigWC appBrandInitConfigWCA02 = k6Var.a0();
            str = "";
            try {
                kotlin.jvm.internal.o.f(appBrandInitConfigWCA02, "getInitConfig(...)");
                Integer numValueOf = appBrandStatObject != null ? Integer.valueOf(appBrandStatObject.f82713f) : null;
                if (appBrandStatObject != null) {
                    str3 = appBrandStatObject.f82714g;
                    str2 = str4;
                } else {
                    str2 = str4;
                    str3 = null;
                }
                JsApiNavigateToWC$LaunchArgs jsApiNavigateToWC$LaunchArgs = new JsApiNavigateToWC$LaunchArgs(str2, bundleD, appBrandInitConfigWCA02, numValueOf, str3);
                String str5 = this.f277608g;
                if (activity == null) {
                    m2.j("MicroMsg.JsApiNavigateToWC", "halfRestartAppBrandImpl. ipcInvokeMM url=" + str5, null);
                    df0.a.b(jsApiNavigateToWC$LaunchArgs, new u(), new x(yVar, i16, a0Var));
                    return;
                }
                m2.j("MicroMsg.JsApiNavigateToWC", "halfRestartAppBrandImpl.url=" + str5, null);
                s.a(a0.f277467g, activity, jsApiNavigateToWC$LaunchArgs);
                a0Var.getClass();
                String str6 = TextUtils.isEmpty(null) ? "ok" : null;
                if (str6 == null) {
                    str6 = str;
                }
                String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                yVar.a(i16, a0Var.u(str6, jSONObject));
            } catch (Exception e17) {
                e = e17;
                String str8 = "fail " + e.getMessage();
                a0Var.getClass();
                if (TextUtils.isEmpty(str8)) {
                    str8 = "fail:internal error";
                }
                String str9 = str8 == null ? str : str8;
                String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 4);
                } catch (Exception e18) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                yVar.a(i16, a0Var.u(str9, jSONObject2));
            }
        } catch (Exception e19) {
            e = e19;
            str = "";
        }
    }
}
