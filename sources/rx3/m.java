package rx3;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.Map;
import nx3.n0;
import org.json.JSONObject;
import pw3.l0;
import tw4.e1;

/* loaded from: classes4.dex */
public final class m implements vs3.c {

    /* renamed from: a */
    public final String f350623a;

    /* renamed from: b */
    public final Context f350624b;

    /* renamed from: c */
    public final boolean f350625c;

    /* renamed from: d */
    public final WeakReference f350626d;

    public m(String str, di5.q qVar, Context context, boolean z16) {
        this.f350623a = str;
        this.f350624b = context;
        this.f350625c = z16;
        this.f350626d = new WeakReference(qVar);
    }

    public void a(Map value) {
        String string;
        String string2;
        String string3;
        String string4;
        n0 n0VarR7;
        SnsMethodCalculate.markStartTimeMs("onGeoCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$GeoCallbackToJS");
        kotlin.jvm.internal.o.g(value, "value");
        try {
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            m2.j("RequestGeoLocationHelper", "onGeoCallback is called!", null);
            String str = this.f350623a;
            di5.q qVar = (di5.q) this.f350626d.get();
            if (str != null && qVar != null) {
                Object obj = value.get("ret");
                boolean zB = kotlin.jvm.internal.o.b(obj, 0);
                Context context = this.f350624b;
                String str2 = "";
                if (zB) {
                    JSONObject jSONObject = new JSONObject();
                    if (context != null) {
                        SnsMethodCalculate.markStartTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
                        n0VarR7 = context instanceof SnsAdNativeLandingPagesUI ? ((SnsAdNativeLandingPagesUI) context).r7() : context instanceof VideoFullScreenActivity ? ((VideoFullScreenActivity) context).K6() : new n0();
                        SnsMethodCalculate.markEndTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
                    } else {
                        n0VarR7 = null;
                    }
                    String strK = n0VarR7 != null ? n0VarR7.k() : null;
                    if (strK == null) {
                        strK = "";
                    }
                    jSONObject.put("snsid", strK);
                    String strO = n0VarR7 != null ? n0VarR7.o() : null;
                    if (strO != null) {
                        str2 = strO;
                    }
                    jSONObject.put("uxinfo", str2);
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, n0VarR7 != null ? n0VarR7.l() : 0);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "system");
                    jSONObject2.put("status", "ok");
                    jSONObject.put("extInfo", jSONObject2);
                    String string5 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string5, "toString(...)");
                    l0.a("location_ad_auth_report", string5);
                } else if (kotlin.jvm.internal.o.b(obj, 1) && this.f350625c && context != null) {
                    Resources resources = context.getResources();
                    if (resources == null || (string = resources.getString(R.string.hhm)) == null) {
                        string = "";
                    }
                    Resources resources2 = context.getResources();
                    String str3 = (resources2 == null || (string4 = resources2.getString(R.string.hht)) == null) ? "" : string4;
                    Resources resources3 = context.getResources();
                    String str4 = (resources3 == null || (string3 = resources3.getString(R.string.g6z)) == null) ? "" : string3;
                    Resources resources4 = context.getResources();
                    e1.B(context, string, str3, str4, (resources4 == null || (string2 = resources4.getString(R.string.sg)) == null) ? "" : string2, false, new l(context), null);
                }
                qVar.invoke(str, "GEO", value);
            }
        } catch (Throwable unused) {
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
            m2.e("RequestGeoLocationHelper", "there is a exception in onGeoCallback", null);
        }
        SnsMethodCalculate.markEndTimeMs("onGeoCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$GeoCallbackToJS");
    }
}
