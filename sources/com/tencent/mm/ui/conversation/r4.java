package com.tencent.mm.ui.conversation;

import android.view.View;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class r4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f195182d;

    public r4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f195182d = enterpriseConversationFmUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f195182d;
        com.tencent.mm.ui.z3.b(enterpriseConversationFmUI.getContext(), enterpriseConversationFmUI.f194412n, 3);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
