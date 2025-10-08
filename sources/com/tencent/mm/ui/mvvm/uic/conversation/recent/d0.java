package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f196139d;

    public d0(n0 n0Var, x25.l0 l0Var) {
        this.f196139d = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/conversation/recent/RecentConversationMultiSelectTopMenuUIC$onCreate$1$10$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n0 n0Var = this.f196139d;
        n0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("KSelectUserList", "notify@all");
        n0Var.getActivity().setResult(-1, intent);
        n0Var.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/conversation/recent/RecentConversationMultiSelectTopMenuUIC$onCreate$1$10$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
