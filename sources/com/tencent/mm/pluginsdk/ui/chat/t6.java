package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180233d;

    public t6(n7 n7Var) {
        this.f180233d = n7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$fullScreenEdtLayout$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n7 n7Var = this.f180233d;
        n7Var.f180121c.j();
        InputMethodManager inputMethodManager = (InputMethodManager) ((oh5.n) n7Var.f180128j).getValue();
        com.tencent.mm.sdk.platformtools.m2.j("ChatFooterKt", "fulledt container click called " + (inputMethodManager != null ? Boolean.valueOf(inputMethodManager.showSoftInput(n7Var.f180121c.view(), 0)) : null), null);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$fullScreenEdtLayout$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
