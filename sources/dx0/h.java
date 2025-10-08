package dx0;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class h implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f216937d;

    public h(l lVar) {
        this.f216937d = lVar;
    }

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        m2.j("MicroMsg.MagicNewPlayable.JsApiPredownloadPlayablePackage", "onRunningStateChanged appId:" + str + " state:" + bVar, null);
        int i16 = bVar == null ? -1 : g.f216936a[bVar.ordinal()];
        if (i16 != 1) {
            if (i16 == 2) {
                ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).da();
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).sa();
                return;
            }
        }
        AppBrandRuntime runtime = ((y) this.f216937d).getRuntime();
        o.e(runtime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
        if (((k6) runtime).x1()) {
            m2.j("MicroMsg.MagicNewPlayable.JsApiPredownloadPlayablePackage", "onRunningStateChanged background but in preRender Mode", null);
        } else {
            ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).aa();
        }
    }
}
