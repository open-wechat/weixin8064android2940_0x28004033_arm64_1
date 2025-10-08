package r81;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.c3;
import r51.f3;

/* loaded from: classes11.dex */
public class f implements w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f343118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f343119e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f343120f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f343121g;

    public f(g gVar, t tVar, l lVar, JSONObject jSONObject) {
        this.f343121g = gVar;
        this.f343118d = tVar;
        this.f343119e = lVar;
        this.f343120f = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "onDestroy", null);
        this.f343118d.n(this);
        this.f343121g.f343125m = null;
        f3.a(this.f343119e.getAppId(), c3.b(this.f343119e, this.f343120f));
        this.f343121g.f343122g.quitSafely();
    }
}
