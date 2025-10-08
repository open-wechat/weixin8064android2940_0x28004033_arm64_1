package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f196211d;

    public y(a0 a0Var) {
        this.f196211d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/conversation/recent/RecentConversationHeaderUIC$updateView$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f196211d;
        int i16 = a0Var.f196115f;
        if (i16 == 1) {
            ft4.f fVarD3 = a0Var.D3();
            if (fVarD3 != null) {
                fVarD3.v(new y25.c(1));
            }
        } else if (i16 == 2) {
            ft4.f fVarD32 = a0Var.D3();
            if (fVarD32 != null) {
                fVarD32.v(new y25.c(2));
            }
        } else if (i16 == 3) {
            i1 i1Var = new i1((Context) a0Var.getContext(), 1, false);
            i1Var.f198461i = new u(a0Var);
            i1Var.f198469q = new v(a0Var);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/conversation/recent/RecentConversationHeaderUIC$updateView$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
