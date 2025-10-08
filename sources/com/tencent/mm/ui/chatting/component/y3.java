package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e5 f188358d;

    public y3(e5 e5Var) {
        this.f188358d = e5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChattingMoreComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e5 e5Var = this.f188358d;
        hx4.w wVar = (hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class);
        g73.a aVar = (g73.a) view.getTag();
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
        if (kVar.S0(aVar)) {
            int iG0 = kVar.G0();
            ((tg) ((hx4.l1) e5Var.f186947d.f315255c.a(hx4.l1.class))).k0();
            e5Var.f187306f.b();
            e5Var.f187305e.setVisibility(0);
            e5Var.f187305e.c(iG0);
        }
        e5Var.f186947d.f315257e.R(aVar.f236580a, aVar.a());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
