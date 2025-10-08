package rx3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import nx3.n0;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public final class r implements l3 {

    /* renamed from: a */
    public final /* synthetic */ di5.a f350641a;

    /* renamed from: b */
    public final /* synthetic */ String f350642b;

    /* renamed from: c */
    public final /* synthetic */ String f350643c;

    /* renamed from: d */
    public final /* synthetic */ Context f350644d;

    /* renamed from: e */
    public final /* synthetic */ boolean f350645e;

    /* renamed from: f */
    public final /* synthetic */ di5.q f350646f;

    /* renamed from: g */
    public final /* synthetic */ o3 f350647g;

    public r(di5.a aVar, String str, String str2, Context context, boolean z16, di5.q qVar, o3 o3Var) {
        this.f350641a = aVar;
        this.f350642b = str;
        this.f350643c = str2;
        this.f350644d = context;
        this.f350645e = z16;
        this.f350646f = qVar;
        this.f350647g = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$rightClickFunc$1");
        r4 r4VarH = r4.H("sns_ad_landing_page_key");
        if (r4VarH == null) {
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$rightClickFunc$1");
            return;
        }
        r4VarH.putBoolean("canRequestLBS", true);
        s sVar = s.f350648a;
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper");
        m2.j("RequestGeoLocationHelper", "showLBSAuthDialog and confirm!", null);
        di5.a aVar = this.f350641a;
        if (aVar != null) {
            aVar.invoke();
        }
        sVar.d(this.f350642b, this.f350643c, this.f350644d, this.f350645e, this.f350646f);
        this.f350647g.z();
        JSONObject jSONObject = new JSONObject();
        n0 n0VarB = sVar.b(this.f350644d);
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
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$rightClickFunc$1");
    }
}
