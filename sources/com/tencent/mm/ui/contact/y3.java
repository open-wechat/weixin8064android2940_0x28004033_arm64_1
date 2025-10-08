package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f194307d;

    public y3(z3 z3Var) {
        this.f194307d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/FMessageContactView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nt0.n8.b().q().w(143618, 0);
        oq4.l.j(this.f194307d.f194320d, "subapp", ".ui.friend.FMessageConversationUI", new Intent(), null);
        ie0.a.h(this, "com/tencent/mm/ui/contact/FMessageContactView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
