package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionBarSearchView f197146d;

    public h(ActionBarSearchView actionBarSearchView) {
        this.f197146d = actionBarSearchView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        j7 j7Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ActionBarSearchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = p.CLEAR;
        ActionBarSearchView actionBarSearchView = this.f197146d;
        if (pVar == actionBarSearchView.f196742g) {
            actionBarSearchView.f(true);
            o oVar = actionBarSearchView.f196746n;
            if (oVar != null && (j7Var = ((x6) oVar).f197507a.f197216i) != null) {
                j7Var.J1();
            }
        } else {
            actionBarSearchView.i(p.VOICE_SEARCH);
            o oVar2 = actionBarSearchView.f196746n;
            if (oVar2 != null) {
                k7 k7Var = ((x6) oVar2).f197507a;
                if (k7Var.f197210c) {
                    k7Var.p();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/ActionBarSearchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
