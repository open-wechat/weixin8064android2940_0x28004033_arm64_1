package ne;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;
import fk.w2;

/* loaded from: classes8.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f310587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f310588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SkylineRuntime f310589f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.l0 f310590g;

    public j(int i16, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, SkylineRuntime skylineRuntime, com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var) {
        this.f310587d = i16;
        this.f310588e = tVar;
        this.f310589f = skylineRuntime;
        this.f310590g = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("AppServiceSkylineExtensionImpl", "initJSEngine on JsThread " + this.f310587d, null);
        ke.h.f288610a.getClass();
        if (ke.h.f288614e) {
            com.tencent.mm.plugin.appbrand.jsruntime.t tVar = this.f310588e;
            if (tVar instanceof com.tencent.mm.plugin.appbrand.jsruntime.o0) {
                kotlin.jvm.internal.o.e(tVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsruntime.AppBrandNodeJSBasedJsEngine");
                fk.q0 q0Var = ((com.tencent.mm.plugin.appbrand.jsruntime.o0) tVar).f79054g;
                if (q0Var != null) {
                    w2 w2Var = new w2();
                    w2Var.f230163e = true;
                    w2Var.b(q0Var);
                }
            }
        }
        SkylineRuntime skylineRuntime = this.f310589f;
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = this.f310590g;
        skylineRuntime.initJSEngine(l0Var.Q(), l0Var.L(), l0Var.B());
    }
}
