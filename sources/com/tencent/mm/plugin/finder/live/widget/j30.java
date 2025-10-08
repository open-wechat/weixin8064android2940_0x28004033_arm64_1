package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class j30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f112156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j30(v30 v30Var) {
        super(0);
        this.f112156d = v30Var;
    }

    @Override // di5.a
    public Object invoke() {
        v30 v30Var = this.f112156d;
        v30Var.u1(false);
        com.tencent.mm.sdk.platformtools.m2.j(v30Var.f113376r, "[ken_stopPostLike]", null);
        ld2.u.n(v30Var, null, kotlinx.coroutines.z0.UNDISPATCHED, new r30(v30Var, null), 1, null);
        return oh5.f0.f319900a;
    }
}
