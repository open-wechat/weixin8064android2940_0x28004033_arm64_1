package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class c8 implements ia2.f {

    /* renamed from: a */
    public final /* synthetic */ d8 f111416a;

    public c8(d8 d8Var) {
        this.f111416a = d8Var;
    }

    @Override // ia2.f
    public void onAnimationEnd() {
        d8 d8Var = this.f111416a;
        com.tencent.mm.sdk.platformtools.m2.j(d8Var.f111541d, "onAnimationEnd status:" + d8Var.f111552o, null);
        int i16 = d8Var.f111552o;
        d8Var.getClass();
        if (i16 == 0) {
            d8Var.c().setVisibility(8);
            d8Var.a().c();
        }
    }

    @Override // ia2.f
    public void onAnimationStart() {
        d8 d8Var = this.f111416a;
        com.tencent.mm.sdk.platformtools.m2.j(d8Var.f111541d, "onAnimationStart status:" + d8Var.f111552o, null);
        int i16 = d8Var.f111552o;
        d8Var.getClass();
        if (i16 == 0) {
            if (((zd2.d4) d8Var.f111540c.P0(zd2.d4.class)).f443706s.size() == 1) {
                d8Var.a().f();
            }
        }
    }
}
