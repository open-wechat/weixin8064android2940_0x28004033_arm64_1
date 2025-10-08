package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179918d;

    public c3(ChatFooter chatFooter) {
        this.f179918d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$70", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p4 p4Var = this.f179918d.R;
        if (p4Var != null) {
            p4Var.a(false);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$70", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
