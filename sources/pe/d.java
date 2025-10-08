package pe;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f326688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f326689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f326690f;

    public d(y yVar, int i16, e eVar) {
        this.f326688d = yVar;
        this.f326689e = i16;
        this.f326690f = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g3 g3VarD0;
        y yVar = this.f326688d;
        AppBrandRuntime runtime = yVar.getRuntime();
        boolean zQ = (runtime == null || (g3VarD0 = runtime.d0()) == null) ? false : g3VarD0.Q(true);
        m2.j("JsApiInitPreloadSkylineView", "preloadNextSkylineView isOk:" + zQ, null);
        e eVar = this.f326690f;
        int i16 = this.f326689e;
        if (zQ) {
            yVar.a(i16, eVar.o("ok"));
        } else {
            yVar.a(i16, eVar.o("fail"));
        }
    }
}
