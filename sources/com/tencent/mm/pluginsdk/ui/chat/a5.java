package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f179865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179866e;

    public a5(d5 d5Var, ChatFooter chatFooter) {
        this.f179865d = d5Var;
        this.f179866e = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/CustomFullScreenEditHelper$chatFooterEnterFullScreenBtn$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d5 d5Var = this.f179865d;
        d5Var.p();
        zp4.a.f446791a.a(2, this.f179866e.getChattingContext() != null ? d5Var.e() : null);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/CustomFullScreenEditHelper$chatFooterEnterFullScreenBtn$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
