package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.plugin.transvoice.ui.LanguageChoiceLayout;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180072d;

    public k2(ChatFooter chatFooter) {
        this.f180072d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180072d;
        if (chatFooter.V1) {
            chatFooter.F1.hideSoftInputFromWindow(chatFooter.D3.getWindowToken(), 0);
        }
        LanguageChoiceLayout languageChoiceLayout = chatFooter.L3;
        int i16 = chatFooter.f179782w5;
        languageChoiceLayout.setVisibility(0);
        languageChoiceLayout.f165432g.post(new ia4.j(languageChoiceLayout, i16));
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
