package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class sc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb f188082d;

    public sc(tb tbVar) {
        this.f188082d = tbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/HeaderComponent$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
        tb tbVar = this.f188082d;
        if (((ia0.f1) k0Var).Ba(tbVar.f186947d.s().h1())) {
            tb.i0(tbVar);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/HeaderComponent$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
