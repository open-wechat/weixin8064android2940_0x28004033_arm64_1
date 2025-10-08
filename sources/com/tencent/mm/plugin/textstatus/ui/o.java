package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f164207d;

    public o(p pVar) {
        this.f164207d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/HalfScreenLikeActionBarUIC$onCreateAfter$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f164207d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/HalfScreenLikeActionBarUIC$onCreateAfter$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
