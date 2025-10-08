package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f126182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(n2 n2Var) {
        super(0);
        this.f126182d = n2Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = this.f126182d.f127148d;
        if (hVar != null) {
            hVar.d0(false);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("multiTaskHelper");
        throw null;
    }
}
