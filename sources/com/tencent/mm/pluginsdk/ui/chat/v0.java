package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class v0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180271d;

    public v0(ChatFooter chatFooter) {
        this.f180271d = chatFooter;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$20", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ai4.l lVar = ChatFooter.f179661y5;
        this.f180271d.getClass();
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$20", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
