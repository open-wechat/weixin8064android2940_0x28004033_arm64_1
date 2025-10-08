package s41;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f351746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f351747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MagicBrush f351748f;

    public f(l lVar, h hVar, MagicBrush magicBrush) {
        this.f351746d = lVar;
        this.f351747e = hVar;
        this.f351748f = magicBrush;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public final void c() {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "background", null);
        l lVar = this.f351746d;
        if (((p5) lVar).getRuntime().q0()) {
            return;
        }
        r41.b bVar = r41.d.f341919c;
        String appId = ((p5) lVar).getAppId();
        o.f(appId, "getAppId(...)");
        r41.d dVarA = bVar.a(appId);
        dVarA.b(this.f351747e.f351754i);
        if (dVarA.d() == 0) {
            this.f351748f.e();
        }
    }
}
