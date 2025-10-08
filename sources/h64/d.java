package h64;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.sdk.platformtools.m2;
import e64.x1;
import gl.d4;
import h21.b5;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f259415a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f259416b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e64.j0 f259417c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f259418d;

    public d(String str, x1 x1Var, e64.j0 j0Var, di5.a aVar) {
        this.f259415a = str;
        this.f259416b = x1Var;
        this.f259417c = j0Var;
        this.f259418d = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(b5 b5Var) throws JSONException {
        m2.j("MicroMsg.TextStatus.ExtJumpInfoHandler", "onGetWeAppInfo() called with: info = " + b5Var, null);
        if (b5Var != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(d4.COL_USERNAME, this.f259415a);
            x1 x1Var = this.f259416b;
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, x1Var.f219381e);
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0 = b5Var.F0();
            jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, wxaAttributes$WxaVersionInfoF0 != null ? wxaAttributes$WxaVersionInfoF0.f73023d : 0);
            jSONObject.put("versionType", x1Var.f219383g);
            String str = b5Var.field_smallHeadURL;
            if (str == null) {
                str = "";
            }
            jSONObject.put("headImageURL", str);
            this.f259417c.f219191f = jSONObject.toString();
        }
        this.f259418d.invoke();
    }
}
