package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooterCustom f188432d;

    public d2(ChatFooterCustom chatFooterCustom) {
        this.f188432d = chatFooterCustom;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChatFooterCustom$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ChatFooterCustom.F;
        ChatFooterCustom chatFooterCustom = this.f188432d;
        chatFooterCustom.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "switch footer", null);
        if (chatFooterCustom.f186545i != null) {
            chatFooterCustom.f186544h.a();
            chatFooterCustom.f186545i.a(true);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChatFooterCustom$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
