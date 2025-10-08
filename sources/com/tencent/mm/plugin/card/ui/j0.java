package com.tencent.mm.plugin.card.ui;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class j0 extends um1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f89653a;

    public j0(l0 l0Var) {
        this.f89653a = l0Var;
    }

    @Override // um1.p, um1.q
    public void b(String str) {
        s0 s0Var = this.f89653a.f89684d.f89696d.T;
        if (s0Var != null) {
            q qVar = (q) s0Var;
            qVar.getClass();
            int i16 = CardDetailUI.T;
            CardDetailUI cardDetailUI = qVar.f89746a;
            cardDetailUI.getClass();
            LinkedList linkedList = new LinkedList();
            linkedList.add(cardDetailUI.f89394h);
            cardDetailUI.V6(true);
            rg0.j1.n().f345592b.g(new gm1.z(linkedList));
        }
    }
}
