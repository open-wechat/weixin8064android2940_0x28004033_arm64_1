package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AndroidWxaCommLibV8SnapshotService f85488d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AndroidWxaCommLibV8SnapshotService androidWxaCommLibV8SnapshotService) {
        super(0);
        this.f85488d = androidWxaCommLibV8SnapshotService;
    }

    @Override // di5.a
    public Object invoke() {
        rd5.u0 u0Var = rd5.t0.f344539d;
        i iVar = new i(this.f85488d);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        return t0Var.z(iVar, 3000L, false);
    }
}
