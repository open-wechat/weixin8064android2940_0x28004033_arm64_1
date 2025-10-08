package a71;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.ui.privacy.AppBrandPrivacyPageContainerUI;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 1158;

    @Deprecated
    public static final String NAME = "openWeAppAuthManageList";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        AppBrandRuntime runtime;
        y yVar = (y) lVar;
        if (yVar == null || (runtime = yVar.getRuntime()) == null || runtime.U() == null || jSONObject == null) {
            return;
        }
        sc1.d dVar = AppBrandPrivacyManagePage.f84712e;
        AppBrandRuntime runtime2 = yVar.getRuntime();
        Activity activityU = runtime2 != null ? runtime2.U() : null;
        o.d(activityU);
        dVar.a(activityU, AppBrandPrivacyPageContainerUI.class);
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        yVar.a(i16, u(str, jSONObject2));
    }
}
