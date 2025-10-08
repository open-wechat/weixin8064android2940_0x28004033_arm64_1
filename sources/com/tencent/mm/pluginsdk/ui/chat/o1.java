package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class o1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180150d;

    public o1(ChatFooter chatFooter) {
        this.f180150d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180150d;
        chatFooter.D2.a().f315257e.Z();
        chatFooter.f179747r.removeView(view);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
