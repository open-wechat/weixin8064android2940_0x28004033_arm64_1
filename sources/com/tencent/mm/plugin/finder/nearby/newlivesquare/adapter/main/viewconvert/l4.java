package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

/* loaded from: classes.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f114865d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(String str) {
        super(1);
        this.f114865d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        if (zBooleanValue) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            yc2.r1 r1Var = yc2.r1.f434423e;
            z3Var.a("94", "", strC, "square_card_friend_like_avatar_half", this.f114865d);
        } else {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC2 = fx1.b.c();
            yc2.q1 q1Var = yc2.q1.f434282e;
            z3Var.b("94", strC2, "square_card_friend_like_avatar_half", this.f114865d);
        }
        return oh5.f0.f319900a;
    }
}
