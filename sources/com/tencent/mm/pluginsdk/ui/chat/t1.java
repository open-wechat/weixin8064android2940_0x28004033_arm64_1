package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180226d;

    public t1(ChatFooter chatFooter) {
        this.f180226d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$39", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180226d;
        if (chatFooter.G1 == 1) {
            chatFooter.setMode(2);
        } else {
            chatFooter.setMode(1);
            v4 v4Var = chatFooter.Q;
            if (v4Var != null) {
                v4Var.k(true);
                chatFooter.Q.i(null, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$39", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
