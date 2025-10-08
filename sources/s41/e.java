package s41;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f351743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f351744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MagicBrush f351745f;

    public e(l lVar, h hVar, MagicBrush magicBrush) {
        this.f351743d = lVar;
        this.f351744e = hVar;
        this.f351745f = magicBrush;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public final void b() {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", "foreground", null);
        r41.b bVar = r41.d.f341919c;
        String appId = ((p5) this.f351743d).getAppId();
        o.f(appId, "getAppId(...)");
        r41.d dVarA = bVar.a(appId);
        dVarA.c(this.f351744e.f351754i);
        if (dVarA.d() == 1) {
            this.f351745f.f();
        }
    }
}
