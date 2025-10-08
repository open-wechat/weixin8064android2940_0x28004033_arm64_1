package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88676d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(BizTestUI bizTestUI) {
        super(0);
        this.f88676d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        fv.r rVar = (fv.r) bv4.n0.c(fv.r.class);
        z zVar = new z(this.f88676d);
        gv.f0 f0Var = (gv.f0) rVar;
        synchronized (f0Var) {
            f0Var.ga(0);
            gv.v0 v0Var = f0Var.f256284e;
            if (v0Var != null) {
                v0Var.h0("__wxLib__.adTestAction(null,{args:{testAction:'setTestInfo'}})", zVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
