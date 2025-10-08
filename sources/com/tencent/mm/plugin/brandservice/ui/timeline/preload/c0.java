package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f88837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var) {
        super(0);
        this.f88837d = e0Var;
    }

    public static final Long[] a(e0 e0Var, long j16, long j17) {
        Long[] lArr = {Long.valueOf(j17 - j16), Long.valueOf(j17 - e0Var.f88877j)};
        e0.a(e0Var, lArr, j16, j17);
        return lArr;
    }

    @Override // di5.a
    public Object invoke() {
        e0 e0Var = this.f88837d;
        e0Var.getClass();
        if (e0Var.f88877j == -1) {
            e0Var.f88877j = e0Var.f88895u;
        }
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(19);
        l0Var.a(Long.valueOf(e0Var.f88883m));
        l0Var.a(Long.valueOf(e0Var.f88881l));
        Long[] lArr = {Long.valueOf(e0Var.f88895u - e0Var.f88877j), Long.valueOf(e0Var.f88895u - e0Var.f88877j)};
        e0.a(e0Var, lArr, e0Var.f88895u);
        l0Var.b(lArr);
        Long[] lArr2 = {Long.valueOf(e0Var.f88896v - e0Var.f88895u), Long.valueOf(e0Var.f88896v - e0Var.f88877j)};
        e0.a(e0Var, lArr2, e0Var.f88895u, e0Var.f88896v);
        l0Var.b(lArr2);
        Long[] lArr3 = {0L, Long.valueOf(0 - e0Var.f88877j)};
        e0.a(e0Var, lArr3, 0, 0);
        l0Var.b(lArr3);
        Long[] lArr4 = {Long.valueOf(e0Var.A - e0Var.f88900z), Long.valueOf(e0Var.A - e0Var.f88877j)};
        e0.a(e0Var, lArr4, e0Var.f88900z, e0Var.A);
        l0Var.b(lArr4);
        Long[] lArr5 = {0L, Long.valueOf(0 - e0Var.f88877j)};
        e0.a(e0Var, lArr5, 0, 0);
        l0Var.b(lArr5);
        Long[] lArr6 = {0L, Long.valueOf(0 - e0Var.f88877j)};
        e0.a(e0Var, lArr6, 0, 0);
        l0Var.b(lArr6);
        Long[] lArr7 = {Long.valueOf(e0Var.f88894t - 0), Long.valueOf(e0Var.f88894t - e0Var.f88877j)};
        e0.a(e0Var, lArr7, 0, e0Var.f88894t);
        l0Var.b(lArr7);
        Long[] lArr8 = {Long.valueOf(e0Var.f88893s - e0Var.f88892r), Long.valueOf(e0Var.f88893s - e0Var.f88877j)};
        e0.a(e0Var, lArr8, e0Var.f88892r, e0Var.f88893s);
        l0Var.b(lArr8);
        Long[] lArr9 = {Long.valueOf(e0Var.f88898x - e0Var.f88897w), Long.valueOf(e0Var.f88898x - e0Var.f88877j)};
        e0.a(e0Var, lArr9, e0Var.f88897w, e0Var.f88898x);
        l0Var.b(lArr9);
        l0Var.b(a(e0Var, e0Var.C, e0Var.D));
        l0Var.b(a(e0Var, e0Var.D, e0Var.E));
        l0Var.b(a(e0Var, e0Var.E, e0Var.F));
        l0Var.b(a(e0Var, e0Var.F, e0Var.G));
        l0Var.b(a(e0Var, e0Var.G, e0Var.H));
        l0Var.b(a(e0Var, e0Var.H, e0Var.I));
        l0Var.b(a(e0Var, e0Var.I, e0Var.f88858J));
        l0Var.b(a(e0Var, e0Var.f88858J, e0Var.K));
        return (Long[]) l0Var.d(new Long[l0Var.c()]);
    }
}
