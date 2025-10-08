package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class g9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f106724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(s9 s9Var) {
        super(0);
        this.f106724d = s9Var;
    }

    @Override // di5.a
    public Object invoke() {
        s9 s9Var = this.f106724d;
        s9Var.getClass();
        if (md2.k4.f304092a.L0().getBoolean("FRAME_SCALE_TIPS_SHOW_KEY", true) && s9Var.f108236v == 1) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            s9Var.f108233s = ld2.u.n(s9Var, kotlinx.coroutines.internal.b0.f293133a, null, new i9(s9Var, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
