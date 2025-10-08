package com.tencent.mm.ui.chatting.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f190362d;

    public i0(k0 k0Var) {
        this.f190362d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/view/QuoteTipsPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f190362d;
        View.OnClickListener onClickListener = k0Var.f190383k;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        k0Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/view/QuoteTipsPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
