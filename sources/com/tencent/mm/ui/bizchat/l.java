package com.tencent.mm.ui.bizchat;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import com.tencent.mm.ui.z3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186376d;

    public l(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186376d = bizChatConversationFmUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatConversationUI$BizChatConversationFmUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186376d;
        Activity context = bizChatConversationFmUI.getContext();
        int i16 = BizChatConversationUI.BizChatConversationFmUI.f186305y;
        z3.b(context, bizChatConversationFmUI.O(), 4);
        ie0.a.h(this, "com/tencent/mm/ui/bizchat/BizChatConversationUI$BizChatConversationFmUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
