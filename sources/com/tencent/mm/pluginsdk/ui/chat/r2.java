package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class r2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180198d;

    public r2(ChatFooter chatFooter) {
        this.f180198d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$60", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180198d;
        if (chatFooter.Q != null) {
            chatFooter.f179727n4 = false;
            chatFooter.f179744q3.b(7);
            v4 v4Var = chatFooter.Q;
            v4Var.o(v4Var.a(), chatFooter.Z4, chatFooter.getQuoteMsgInfo());
            ChatFooter.o(chatFooter);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$60", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
