package s41;

import android.view.Surface;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import ng.t;

/* loaded from: classes8.dex */
public final class b implements w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f351734d;

    public b(h hVar) {
        this.f351734d = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        h hVar = this.f351734d;
        Surface surface = hVar.f351757o;
        if (surface != null) {
            try {
                t tVar = hVar.f351756n;
                if (tVar != null) {
                    tVar.a(surface, false);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrand.SameLayer.AppBrandWebGLPluginHandler", e16, "handle page.onDestroy", new Object[0]);
            }
            hVar.f351757o = null;
        }
        p5 p5Var = hVar.f351753h;
        if (p5Var != null) {
            p5Var.n(this);
        } else {
            o.o("componentView");
            throw null;
        }
    }
}
