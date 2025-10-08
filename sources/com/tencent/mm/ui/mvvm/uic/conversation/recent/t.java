package com.tencent.mm.ui.mvvm.uic.conversation.recent;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f196191d;

    /* renamed from: e */
    public final /* synthetic */ boolean f196192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, boolean z16) {
        super(1);
        this.f196191d = a0Var;
        this.f196192e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        a0 a0Var = this.f196191d;
        if (dVar != null && (dVar instanceof x25.e)) {
            a0Var.I3(state, true);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.b)) {
            if (!this.f196192e) {
                a0Var.I3(state, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
