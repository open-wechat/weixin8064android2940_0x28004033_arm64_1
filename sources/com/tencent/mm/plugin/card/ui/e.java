package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ir5;
import wq4.o06;
import wq4.pr;
import wq4.wr5;

/* loaded from: classes13.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardAcceptCardListUI f89607d;

    public e(CardAcceptCardListUI cardAcceptCardListUI) {
        this.f89607d = cardAcceptCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardAcceptCardListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CardAcceptCardListUI cardAcceptCardListUI = this.f89607d;
        if (cardAcceptCardListUI.D) {
            LinkedList linkedListK6 = CardAcceptCardListUI.K6(cardAcceptCardListUI);
            cardAcceptCardListUI.O6(true);
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < linkedListK6.size(); i16++) {
                pr prVar = (pr) linkedListK6.get(i16);
                ir5 ir5Var = new ir5();
                ir5Var.f401828e = prVar.f407578d;
                ir5Var.f401829f = prVar.f407579e;
                ir5Var.f401831h = cardAcceptCardListUI.A;
                ir5Var.f401830g = cardAcceptCardListUI.B;
                ir5Var.f401832i = cardAcceptCardListUI.f89374z;
                linkedList.add(ir5Var);
            }
            wr5 wr5VarO = um1.a0.o(cardAcceptCardListUI.E, cardAcceptCardListUI.H, cardAcceptCardListUI.I);
            o06 o06Var = new o06();
            o06Var.f406176d = cardAcceptCardListUI.M;
            rg0.j1.n().f345592b.g(new om1.e(0, linkedList, "", cardAcceptCardListUI.C, wr5VarO, cardAcceptCardListUI.f89373y, o06Var));
        } else {
            LinkedList linkedListK62 = CardAcceptCardListUI.K6(cardAcceptCardListUI);
            cardAcceptCardListUI.O6(true);
            rg0.j1.n().f345592b.g(new gm1.x(linkedListK62, cardAcceptCardListUI.f89373y, cardAcceptCardListUI.A, cardAcceptCardListUI.B, cardAcceptCardListUI.f89374z));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
