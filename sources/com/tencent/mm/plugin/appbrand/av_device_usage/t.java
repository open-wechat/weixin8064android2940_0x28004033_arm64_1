package com.tencent.mm.plugin.appbrand.av_device_usage;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f72326d;

    /* renamed from: e */
    public final /* synthetic */ u f72327e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(i iVar, u uVar) {
        super(0);
        this.f72326d = iVar;
        this.f72327e = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.g0 g0Var = this.f72326d.f72299b;
        u uVar = this.f72327e;
        g0Var.observe(uVar.f72328d.getLifecycleOwner(), uVar);
        return oh5.f0.f319900a;
    }
}
