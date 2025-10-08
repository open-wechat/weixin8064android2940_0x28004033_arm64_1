package gu;

/* loaded from: classes12.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f256082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(g2 g2Var) {
        super(0);
        this.f256082d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        ((ou.o0) ((nu.i) bv4.n0.c(nu.i.class))).fa(8);
        StringBuilder sb6 = new StringBuilder("shouldPrelayoutMagicCardWhenMainSessionExpose ");
        g2 g2Var = this.f256082d;
        sb6.append(g2Var.f255924m);
        com.tencent.mm.sdk.platformtools.m2.j(g2Var.f255918d, sb6.toString(), null);
        if (g2Var.f255924m) {
            g2Var.f255924m = false;
            com.tencent.wechat.aff.brand_service.u.f202671b.e(d2.f255893a);
        }
        return oh5.f0.f319900a;
    }
}
