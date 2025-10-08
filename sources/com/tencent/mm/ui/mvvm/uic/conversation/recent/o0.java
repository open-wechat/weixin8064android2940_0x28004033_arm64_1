package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.View;
import com.tencent.mm.R;
import hl.i1;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r0 f196172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var) {
        super(1);
        this.f196172d = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        r0 r0Var = this.f196172d;
        if (f0Var != null) {
            ((i1) ((oh5.n) r0Var.f196186d).getValue()).b().setVisibility(0);
            View viewFindViewById = ((i1) ((oh5.n) r0Var.f196186d).getValue()).b().findViewById(R.id.k12);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.ahm);
            }
        }
        x25.r0 r0Var2 = (x25.r0) state.a(x25.r0.class);
        if (r0Var2 != null && (eVar = r0Var2.f233568a) != null && (eVar instanceof x25.u0)) {
            if (((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                s25.j jVar = r0Var2.f419632b;
                jVar.getClass();
                if (jVar.f351532h.d(jVar)) {
                    ((i1) ((oh5.n) r0Var.f196186d).getValue()).b().c();
                    ((i1) ((oh5.n) r0Var.f196186d).getValue()).b().clearFocus();
                    r0Var.E3();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
