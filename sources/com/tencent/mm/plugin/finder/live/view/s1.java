package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f110268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(t1 t1Var) {
        super(0);
        this.f110268d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.plugin.s9 s9Var = this.f110268d.getLiveStartUIC().f210434h;
        if (s9Var != null) {
            s9Var.u1();
        }
        return oh5.f0.f319900a;
    }
}
