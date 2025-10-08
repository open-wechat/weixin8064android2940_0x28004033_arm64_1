package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f101304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(l2 l2Var) {
        super(1);
        this.f101304d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        hi2.v1 state = (hi2.v1) obj;
        kotlin.jvm.internal.o.g(state, "state");
        boolean z16 = state instanceof hi2.u1;
        l2 l2Var = this.f101304d;
        if (z16) {
            ah0.v.V(new i2(state, l2Var));
        } else if (state instanceof hi2.t1) {
            ah0.v.V(new j2(l2Var, state));
        }
        return oh5.f0.f319900a;
    }
}
