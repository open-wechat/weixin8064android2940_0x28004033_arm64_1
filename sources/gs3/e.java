package gs3;

import android.content.Context;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import nx3.n0;
import org.json.JSONObject;
import rx3.k;
import uq3.x;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f255604a = new e();

    public static final /* synthetic */ void a(e eVar, k kVar, String str, int i16, String str2) {
        SnsMethodCalculate.markStartTimeMs("access$callbackJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
        eVar.b(kVar, str, i16, str2);
        SnsMethodCalculate.markEndTimeMs("access$callbackJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
    }

    public static final boolean c(String str, JSONObject paramsJson, k callbacker, n0 landingPageData) {
        SnsMethodCalculate.markStartTimeMs("opFinderFollow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
        o.g(paramsJson, "paramsJson");
        o.g(callbacker, "callbacker");
        o.g(landingPageData, "landingPageData");
        try {
            m2.j("OpFinderJsapiHandler", "opFinderFollow, paramsJson=" + paramsJson, null);
            x xVar = new x();
            String strOptString = paramsJson.optString("finderUsername");
            xVar.f375046a = strOptString;
            if (!(strOptString == null || strOptString.length() == 0)) {
                AdLandingPagesProxy.getInstance().addAdFinderContract(xVar, 1, new c(callbacker, str, landingPageData, xVar));
                SnsMethodCalculate.markEndTimeMs("opFinderFollow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
                return true;
            }
            f255604a.b(callbacker, str, -2, "param err");
            m2.e("OpFinderJsapiHandler", "opFinderFollow\uff0c finderUsername empty", null);
            SnsMethodCalculate.markEndTimeMs("opFinderFollow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
            return false;
        } catch (Throwable th6) {
            m2.e("OpFinderJsapiHandler", "opFinderFollow, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("opFinderFollow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
            return false;
        }
    }

    public static final boolean d(Context context, String str, JSONObject paramsJson, k callbacker, n0 landingPageData) {
        SnsMethodCalculate.markStartTimeMs("opOpenFinderProfile", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
        o.g(context, "context");
        o.g(paramsJson, "paramsJson");
        o.g(callbacker, "callbacker");
        o.g(landingPageData, "landingPageData");
        try {
            String strOptString = paramsJson.optString("finderUsername");
            boolean z16 = strOptString == null || strOptString.length() == 0;
            e eVar = f255604a;
            if (z16) {
                eVar.b(callbacker, str, -2, "param err");
                m2.e("OpFinderJsapiHandler", "opOpenFinderProfile\uff0c finderUsername empty", null);
                SnsMethodCalculate.markEndTimeMs("opOpenFinderProfile", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
                return false;
            }
            boolean zDoJumpToFinderProfileUI = AdLandingPagesProxy.getInstance().doJumpToFinderProfileUI(context, strOptString, landingPageData.o(), landingPageData.j(), 7);
            m2.j("OpFinderJsapiHandler", "opOpenFinderProfile\uff0c paramsJson=" + paramsJson + ", ret=" + zDoJumpToFinderProfileUI, null);
            if (zDoJumpToFinderProfileUI) {
                eVar.b(callbacker, str, 0, "ok");
            } else {
                eVar.b(callbacker, str, -1, "jump failed");
            }
            SnsMethodCalculate.markEndTimeMs("opOpenFinderProfile", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
            return zDoJumpToFinderProfileUI;
        } catch (Throwable th6) {
            m2.e("OpFinderJsapiHandler", "opOpenFinderProfile, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("opOpenFinderProfile", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
            return false;
        }
    }

    public static final boolean e(String str, JSONObject paramsJson, k callbacker, n0 landingPageData) {
        SnsMethodCalculate.markStartTimeMs("opQueryFinderFollowState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
        o.g(paramsJson, "paramsJson");
        o.g(callbacker, "callbacker");
        o.g(landingPageData, "landingPageData");
        try {
            m2.j("OpFinderJsapiHandler", "opQueryFinderFollowState, paramsJson=" + paramsJson, null);
            String strOptString = paramsJson.optString("finderUsername");
            if (!(strOptString == null || strOptString.length() == 0)) {
                AdLandingPagesProxy.getInstance().getAdFinderContact(strOptString, new d(callbacker, str));
                SnsMethodCalculate.markEndTimeMs("opQueryFinderFollowState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
                return true;
            }
            f255604a.b(callbacker, str, -2, "param err");
            m2.e("OpFinderJsapiHandler", "opQueryFinderFollowState\uff0c finderUsername empty", null);
            SnsMethodCalculate.markEndTimeMs("opQueryFinderFollowState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
            return false;
        } catch (Throwable th6) {
            m2.e("OpFinderJsapiHandler", "opQueryFinderFollowState out, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("opQueryFinderFollowState", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
            return false;
        }
    }

    public final void b(k kVar, String str, int i16, String str2) {
        SnsMethodCalculate.markStartTimeMs("callbackJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
        m2.j("OpFinderJsapiHandler", "callbackJs, retcode=" + i16 + ", errMsg=" + str2 + ", callbackId=" + str, null);
        HashMap map = new HashMap();
        map.put("ret", Integer.valueOf(i16));
        if (str2 == null) {
            str2 = "";
        }
        map.put("err_msg", str2);
        if (!(str == null || str.length() == 0) && kVar != null) {
            kVar.e(str, "retCode", map);
        }
        SnsMethodCalculate.markEndTimeMs("callbackJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.h5comp.OpFinderJsapiHandler");
    }
}
