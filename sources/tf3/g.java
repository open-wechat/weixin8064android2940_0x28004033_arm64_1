package tf3;

import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r0;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.jx;
import mx0.d0;
import mx0.e0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class g implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f364265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f364266b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f364267c;

    public g(e0 e0Var, d3 d3Var, d0 d0Var) {
        this.f364265a = e0Var;
        this.f364266b = d3Var;
        this.f364267c = d0Var;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        e0 e0Var = this.f364265a;
        try {
            JSONObject jSONObject = new JSONObject(e0Var.f307433e);
            String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            String strOptString2 = jSONObject.optString("pagepath");
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = strOptString;
            boolean z16 = x8.f182599a;
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            jxVar.f213337b = strOptString2;
            jxVar.f213338c = 0;
            jxVar.f213339d = 1192;
            startAppBrandUIFromOuterEvent.e();
            g0.INSTANCE.c(15319, this.f364266b.V0(), Integer.valueOf(e0Var.f307432d), this.f364267c.f307427a);
        } catch (JSONException e16) {
            m2.n("MicroMsg.Profile.OpenIMProfileLogic", e16, "loadProfile", new Object[0]);
        }
        return true;
    }
}
