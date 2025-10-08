package h91;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.launching.y;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.w0;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.mm.plugin.wallet_core.utils.m0;
import com.tencent.mm.plugin.wallet_core.utils.p0;
import com.tencent.mm.plugin.wallet_core.utils.u0;
import com.tencent.mm.sdk.platformtools.x8;
import eo.r0;
import j11.z0;

/* loaded from: classes8.dex */
public abstract class d {
    public void a(String str, int i16, AppBrandStatObject appBrandStatObject, Bundle bundle, Bundle bundle2) {
        appBrandStatObject.f82713f = i16;
        appBrandStatObject.f82714g = r0.a(str);
        if (bundle != null) {
            appBrandStatObject.f82714g += ":" + bundle.getString("stat_send_msg_user");
            appBrandStatObject.f82726v = bundle.getInt("stat_geta8key_msg_scene");
            appBrandStatObject.f82724t = bundle.getString("stat_send_msg_user");
            appBrandStatObject.f82725u = bundle.getString("stat_chat_talker_username");
            appBrandStatObject.f82723s = bundle.getString("stat_msg_id", "").replace("msg_", "").replace("sns_", "");
        }
        appBrandStatObject.f82711d = w0.a(i16, bundle);
        appBrandStatObject.f82712e = w0.b(i16, bundle);
        if (bundle2 != null) {
            appBrandStatObject.f82720p = bundle2.getBundle("stat_get_a8_key_cgi_speed");
        }
        if (i16 == 1037 || i16 == 1018) {
            appBrandStatObject.f82716i = 0;
        } else {
            appBrandStatObject.f82716i = i16;
        }
        appBrandStatObject.f82722r = y.a(i16, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:240:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02df A[Catch: JSONException -> 0x02fa, TryCatch #0 {JSONException -> 0x02fa, blocks: (B:243:0x02d4, B:245:0x02df, B:247:0x02f2), top: B:299:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final h91.c b(android.content.Context r29, java.lang.String r30, int r31, android.os.Bundle r32, android.os.Bundle r33, j11.z0 r34) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h91.d.b(android.content.Context, java.lang.String, int, android.os.Bundle, android.os.Bundle, j11.z0):h91.c");
    }

    public abstract void c(String str, Uri uri, int i16, Bundle bundle, c cVar);

    public final void d(Context context, String str, Uri uri, int i16, Bundle bundle, String str2, Bundle bundle2, z0 z0Var) {
        String queryParameter = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
        boolean z16 = x8.f182599a;
        String str3 = queryParameter == null ? "" : queryParameter;
        int iO = x8.O(uri.getQueryParameter(ProviderConstants.API_COLNAME_FEATURE_VERSION), 0);
        int iO2 = x8.O(uri.getQueryParameter("type"), 0);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        a(str, i16, appBrandStatObject, bundle, bundle2);
        if (bundle != null && bundle2 != null) {
            String string = bundle.getString("stat_chat_talker_username", "");
            String string2 = bundle.getString("stat_send_msg_user", "");
            int i17 = bundle.getInt("pay_qrcode_session_type", 0);
            String string3 = bundle.getString("stat_msg_id", "");
            if (!x8.K0(string3) && string3.startsWith("msg_")) {
                string3 = string3.substring(4);
            }
            String str4 = string3;
            p0 p0Var = p0.f170929g;
            if (i17 == 3) {
                u0.f170955a.a(str2, new WCPaySessionInfoRecorder$JsApiPayInfo(m0.f170895e.b(string2), com.tencent.mm.plugin.wallet_core.utils.r0.f170942e.a(string2), p0Var, string2, bundle.getString("pay_qrcode_timeline_objid"), "", string2));
            } else if (i17 != 0) {
                u0.f170955a.a(str2, new WCPaySessionInfoRecorder$JsApiPayInfo(string, string2, i17, bundle.getString("pay_qrcode_session_name"), str4));
            } else {
                u0.f170955a.a(str2, new WCPaySessionInfoRecorder$JsApiPayInfo(string, string2, 0, "", str4));
            }
        }
        if (z0Var == null) {
            AppBrandLaunchProxyUI.V6(context, str2, null, str3, iO2, iO, appBrandStatObject, null, null);
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = str2;
        w0Var.f275960f = str3;
        w0Var.f275954c = iO2;
        w0Var.f275956d = iO;
        w0Var.f275967k = appBrandStatObject.f82713f;
        w0Var.f275968l = appBrandStatObject.f82714g;
        w0Var.f275969m = appBrandStatObject.f82711d;
        w0Var.f275970n = appBrandStatObject.f82712e;
        w0Var.f275981y = appBrandStatObject.f82726v;
        w0Var.f275979w = appBrandStatObject.f82724t;
        w0Var.f275978v = appBrandStatObject.f82723s;
        w0Var.f275980x = appBrandStatObject.f82725u;
        w0Var.f275957d0 = appBrandStatObject.f82720p;
        w0Var.f275961f0 = appBrandStatObject.f82716i;
        w0Var.f275959e0 = appBrandStatObject.f82722r;
        w0Var.K = z0Var;
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
    }
}
