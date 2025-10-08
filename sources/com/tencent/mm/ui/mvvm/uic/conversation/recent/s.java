package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f196187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var) {
        super(1);
        this.f196187d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.g0 g0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            x25.f0 f0Var = (x25.f0) dVar;
            LinkedList linkedList = state.f419610o;
            a0 a0Var = this.f196187d;
            a0Var.getClass();
            kotlin.jvm.internal.o.g(linkedList, "<set-?>");
            ft4.e eVar = f0Var.f233568a;
            if (eVar != null) {
                g0Var = (x25.g0) eVar;
            } else {
                g0Var = new x25.g0();
                f0Var.f233568a = g0Var;
            }
            g0Var.f419590a[2] = new r(a0Var, state);
        }
        return oh5.f0.f319900a;
    }
}
