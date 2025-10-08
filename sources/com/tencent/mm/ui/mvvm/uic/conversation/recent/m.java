package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.j3;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q f196163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar) {
        super(1);
        this.f196163d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.g0 g0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            x25.f0 f0Var = (x25.f0) dVar;
            if (!x8.L0(j3.d())) {
                ft4.e eVar = f0Var.f233568a;
                if (eVar != null) {
                    g0Var = (x25.g0) eVar;
                } else {
                    g0Var = new x25.g0();
                    f0Var.f233568a = g0Var;
                }
                g0Var.f419590a[1] = new l(this.f196163d);
            }
        }
        return oh5.f0.f319900a;
    }
}
