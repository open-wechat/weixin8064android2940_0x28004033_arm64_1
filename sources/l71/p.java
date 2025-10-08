package l71;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class p implements w {

    /* renamed from: d */
    public final AppBrandVideoView f296329d;

    /* renamed from: e */
    public final t f296330e;

    /* renamed from: f */
    public e4 f296331f;

    /* renamed from: g */
    public int f296332g;

    public p(AppBrandVideoView appBrandVideoView, t tVar) {
        this.f296329d = appBrandVideoView;
        this.f296330e = tVar;
        tVar.f(this);
    }

    public final void a(m5 m5Var, JSONObject jSONObject) {
        if (!(m5Var instanceof n) && !(m5Var instanceof k)) {
            m2.j("MicroMsg.Video.JsApiVideoCallback", "dispatchEvent event %s", m5Var.k());
        }
        this.f296330e.j(m5Var.r(jSONObject.toString()), null);
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.f296329d.getCookieData());
        return jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        this.f296330e.n(this);
        e4 e4Var = this.f296331f;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f296329d.setCallback(null);
    }
}
