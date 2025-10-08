package com.tencent.mm.ui.bizchat;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class q implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186382d;

    public q(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186382d = bizChatConversationFmUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatConversationUI$BizChatConversationFmUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186382d;
        bizChatConversationFmUI.P(((cu0.b) bizChatConversationFmUI.f186310h.getItem(i16)).field_bizChatId);
        ie0.a.h(this, "com/tencent/mm/ui/bizchat/BizChatConversationUI$BizChatConversationFmUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
