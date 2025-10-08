package rx3;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import kotlin.jvm.internal.c0;
import nx3.n0;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f350648a = new s();

    public static final void a(String str, di5.q qVar) {
        SnsMethodCalculate.markStartTimeMs("getCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        r4 r4VarH = r4.H("sns_ad_landing_page_key");
        if (r4VarH == null) {
            SnsMethodCalculate.markEndTimeMs("getCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            return;
        }
        boolean z16 = r4VarH.getBoolean("canAutoFillData", false);
        m2.j("RequestGeoLocationHelper", "getCanAutoFillData() called " + z16, null);
        HashMap map = new HashMap();
        map.put("ret", "0");
        map.put("status", z16 ? "true" : "false");
        if (qVar != null) {
            qVar.invoke(str, "ok", map);
        }
        SnsMethodCalculate.markEndTimeMs("getCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
    }

    public static final void c(String str, String str2, Context context, boolean z16, boolean z17, di5.a aVar, di5.q qVar) {
        SnsMethodCalculate.markStartTimeMs("requestGeoLocation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("requestGeoLocation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            return;
        }
        r4 r4VarH = r4.H("sns_ad_landing_page_key");
        if (r4VarH == null) {
            SnsMethodCalculate.markEndTimeMs("requestGeoLocation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            return;
        }
        if (r4VarH.getBoolean("canRequestLBS", false)) {
            JSONObject jSONObject = new JSONObject();
            s sVar = f350648a;
            n0 n0VarB = sVar.b(context);
            String strK = n0VarB != null ? n0VarB.k() : null;
            if (strK == null) {
                strK = "";
            }
            jSONObject.put("snsid", strK);
            String strO = n0VarB != null ? n0VarB.o() : null;
            jSONObject.put("uxinfo", strO != null ? strO : "");
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, n0VarB != null ? n0VarB.l() : 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "ad");
            jSONObject2.put("status", "ok");
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            l0.a("location_ad_auth_report", string);
            if (aVar != null) {
                aVar.invoke();
            }
            sVar.d(str, str2, context, z17, qVar);
        } else {
            SnsMethodCalculate.markStartTimeMs("showLBSAuthDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            o3 o3Var = new o3(context, 1, 0);
            o3Var.m(context.getString(R.string.f46319sg), context.getString(R.string.f46478x1));
            o3Var.o(0);
            c0 c0Var = new c0();
            q qVar2 = new q(qVar, str, o3Var);
            r rVar = new r(aVar, str, str2, context, z17, qVar, o3Var);
            n nVar = new n(z16, qVar2, c0Var, o3Var);
            o oVar = new o(z16, rVar, c0Var, o3Var);
            o3Var.D = nVar;
            o3Var.E = oVar;
            if (z16) {
                o3Var.l(new p(c0Var, rVar, qVar2));
            }
            o3Var.j(ad.b(context).inflate(R.layout.cp5, (ViewGroup) null));
            o3Var.A();
            SnsMethodCalculate.markEndTimeMs("showLBSAuthDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        }
        SnsMethodCalculate.markEndTimeMs("requestGeoLocation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
    }

    public static final void e(String str, String str2, di5.q qVar) {
        SnsMethodCalculate.markStartTimeMs("setCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("setCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b(str, "true");
        r4 r4VarH = r4.H("sns_ad_landing_page_key");
        if (r4VarH == null) {
            SnsMethodCalculate.markEndTimeMs("setCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            return;
        }
        r4VarH.putBoolean("canAutoFillData", zB);
        m2.j("RequestGeoLocationHelper", "setCanAutoFillData() called " + zB, null);
        HashMap map = new HashMap();
        map.put("ret", "0");
        if (qVar != null) {
            qVar.invoke(str2, "ok", map);
        }
        SnsMethodCalculate.markEndTimeMs("setCanAutoFillData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
    }

    public final n0 b(Context context) {
        SnsMethodCalculate.markStartTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        kotlin.jvm.internal.o.g(context, "<this>");
        n0 n0VarR7 = context instanceof SnsAdNativeLandingPagesUI ? ((SnsAdNativeLandingPagesUI) context).r7() : context instanceof VideoFullScreenActivity ? ((VideoFullScreenActivity) context).K6() : new n0();
        SnsMethodCalculate.markEndTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        return n0VarR7;
    }

    public final void d(String str, String str2, Context context, boolean z16, di5.q qVar) {
        SnsMethodCalculate.markStartTimeMs("requestSystemLbs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        m mVar = new m(str, qVar, context, z16);
        SnsMethodCalculate.markStartTimeMs("makeRequester", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        vs3.d dVar = null;
        if (context != null) {
            try {
                dVar = new vs3.d(context, mVar);
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("makeRequester", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        } else {
            SnsMethodCalculate.markEndTimeMs("makeRequester", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        }
        if (dVar != null) {
            SnsMethodCalculate.markStartTimeMs("request", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            q3 q3Var = dVar.f385896c;
            Runnable runnable = dVar.f385899f;
            try {
                q3Var.removeCallbacks(runnable);
                q3Var.postDelayed(runnable, 20000L);
                dVar.f385898e = str2;
                if (dVar.e()) {
                    SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
                    if (str2 == null) {
                        str2 = "";
                    }
                    AdLandingPagesProxy.getInstance().geoLocation(str2, dVar);
                    SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
                }
            } catch (Throwable unused2) {
            }
            SnsMethodCalculate.markEndTimeMs("request", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        }
        SnsMethodCalculate.markEndTimeMs("requestSystemLbs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
    }
}
