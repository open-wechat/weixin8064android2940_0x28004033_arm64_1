package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180075d;

    public k6(n7 n7Var) {
        this.f180075d = n7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$chatFooterEnterFullScreenBtn$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n7 n7Var = this.f180075d;
        n7Var.p();
        zp4.a.f446791a.a(2, n7Var.f180120b.getChattingContext() != null ? n7Var.e() : null);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$chatFooterEnterFullScreenBtn$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
