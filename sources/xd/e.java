package xd;

import com.tencent.mm.weapp_core.WsBinding;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f422534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f422535e;

    public e(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, g gVar) {
        this.f422534d = tVar;
        this.f422535e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.jsruntime.u uVarR0 = this.f422534d.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        kotlin.jvm.internal.o.f(uVarR0, "getAddon(...)");
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) uVarR0;
        ((WsBinding) ((oh5.n) this.f422535e.f422538a).getValue()).tempInit(l0Var.Q(), l0Var.L());
    }
}
