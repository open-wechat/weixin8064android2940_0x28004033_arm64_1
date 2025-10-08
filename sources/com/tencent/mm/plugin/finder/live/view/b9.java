package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class b9 extends com.tencent.mm.plugin.ball.service.m4 {

    /* renamed from: v */
    public static String f109806v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(wh1.w pageAdapter) {
        super(pageAdapter);
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return false;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(false);
        this.f87720d.M.f87677m = 4;
        super.F1();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        this.f87776n.q(false);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void s2() {
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(true);
        super.s2();
    }

    public final void w2(boolean z16) {
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(z16);
        this.f87720d.M.f87677m = 4;
        super.F1();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
        A1().f87673f = 15;
        G0();
    }
}
