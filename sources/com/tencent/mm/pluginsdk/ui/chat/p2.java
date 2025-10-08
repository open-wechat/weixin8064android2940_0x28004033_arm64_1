package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180166d;

    public p2(ChatFooter chatFooter) {
        this.f180166d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$59", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180166d;
        chatFooter.f179727n4 = false;
        chatFooter.f179744q3.b(6);
        chatFooter.Q.n();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$59", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
