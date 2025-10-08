package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i4 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f194861d;

    public i4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f194861d = enterpriseConversationFmUI;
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
        ie0.a.b("com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f194861d;
        p7 item = enterpriseConversationFmUI.f194410i.getItem(i16);
        p05.v vVarO = EnterpriseConversationUI.EnterpriseConversationFmUI.O(enterpriseConversationFmUI, item);
        if (vVarO != null) {
            vVarO.b(item);
            ie0.a.h(this, "com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseConversationUI", "user should not be null. position:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(enterpriseConversationFmUI.f194410i.getCount()));
            enterpriseConversationFmUI.f194410i.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
