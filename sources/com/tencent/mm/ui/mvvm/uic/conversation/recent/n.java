package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q f196165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar) {
        super(1);
        this.f196165d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        q qVar = this.f196165d;
        if (dVar != null && (dVar instanceof x25.e)) {
            qVar.L3(state);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.b)) {
            qVar.L3(state);
        }
        x25.r0 r0Var = (x25.r0) state.a(x25.r0.class);
        if (r0Var != null) {
            ft4.e eVar = r0Var.f233568a;
            if (eVar == null || !(eVar instanceof x25.u0)) {
                eVar = null;
            } else {
                if (((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                    qVar.K3(r0Var.f419632b.f351530f);
                }
            }
        }
        x25.v0 v0Var = (x25.v0) state.a(x25.v0.class);
        if (v0Var != null) {
            qVar.K3(v0Var.f419652b);
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.k0)) {
            x25.k0 k0Var = (x25.k0) dVar3;
            Iterator it = qVar.f196177d.iterator();
            while (it.hasNext()) {
                u8 u8Var = (u8) it.next();
                u8Var.f194260d.f194272c = false;
                List<String> list = k0Var.f419601b;
                if (list != null) {
                    for (String str : list) {
                        v8 v8Var = u8Var.f194260d;
                        if (kotlin.jvm.internal.o.b(v8Var.f194270a, str)) {
                            v8Var.f194272c = true;
                        }
                    }
                }
            }
            WxRecyclerAdapter wxRecyclerAdapter = qVar.f196179f;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.a0)) {
            q.J3(qVar);
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof y25.c)) {
            q.J3(qVar);
        }
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof x25.j)) {
            q.J3(qVar);
        }
        return oh5.f0.f319900a;
    }
}
