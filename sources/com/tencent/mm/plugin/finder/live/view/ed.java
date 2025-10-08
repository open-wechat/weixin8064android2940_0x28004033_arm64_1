package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes.dex */
public final class ed extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f109919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(String str) {
        super(1);
        this.f109919d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        if (zBooleanValue) {
            yc2.m1 m1Var = yc2.m1.f434097d;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            yc2.r1 r1Var = yc2.r1.f434423e;
            z3Var.a("temp_30", "", strC, "square_card_friend_like_avatar_half", this.f109919d);
        } else {
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC2 = fx1.b.c();
            yc2.q1 q1Var = yc2.q1.f434282e;
            z3Var.b("temp_30", strC2, "square_card_friend_like_avatar_half", this.f109919d);
        }
        return oh5.f0.f319900a;
    }
}
