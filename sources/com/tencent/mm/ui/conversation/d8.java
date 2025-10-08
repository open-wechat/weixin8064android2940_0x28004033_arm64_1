package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.mmdata.rpt.BizMyBizListReportStruct;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class d8 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f194743d;

    public d8(NewBizConversationUI newBizConversationUI) {
        this.f194743d = newBizConversationUI;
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
        ie0.a.b("com/tencent/mm/ui/conversation/NewBizConversationUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        NewBizConversationUI newBizConversationUI = this.f194743d;
        com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) newBizConversationUI.f194454g.getItem(i16);
        newBizConversationUI.f194455h = p3Var;
        newBizConversationUI.f194460p = p3Var.l1();
        com.tencent.mm.storage.p3 p3Var2 = newBizConversationUI.f194455h;
        if (p3Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "user should not be null. position:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(newBizConversationUI.f194454g.getCount()));
            newBizConversationUI.f194454g.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/ui/conversation/NewBizConversationUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(newBizConversationUI.f194460p, true);
        BizMyBizListReportStruct bizMyBizListReportStruct = new BizMyBizListReportStruct();
        bizMyBizListReportStruct.f52700d = 1L;
        bizMyBizListReportStruct.f52701e = newBizConversationUI.f194464t;
        bizMyBizListReportStruct.f52702f = bizMyBizListReportStruct.b("bizusername", p3Var2.l1(), true);
        bizMyBizListReportStruct.f52703g = System.currentTimeMillis();
        bizMyBizListReportStruct.f52704h = d3VarN.z2() ? 1L : 0L;
        bizMyBizListReportStruct.k();
        Intent intent = new Intent(newBizConversationUI, (Class<?>) ChattingUI.class);
        intent.putExtra("Chat_User", p3Var2.l1());
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", newBizConversationUI.f194455h.g1());
        intent.putExtra("biz_click_item_position", i16 + 1);
        if (gk1.n.f247871a.b()) {
            intent.putExtra("KOpenArticleSceneFromScene", 244);
        } else {
            intent.putExtra("KOpenArticleSceneFromScene", 92);
        }
        intent.putExtra("specific_chat_from_scene", 6);
        NewBizConversationUI newBizConversationUI2 = this.f194743d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(newBizConversationUI2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/NewBizConversationUI$10", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        newBizConversationUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(newBizConversationUI2, "com/tencent/mm/ui/conversation/NewBizConversationUI$10", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        t8 t8Var = newBizConversationUI.f194454g;
        t8Var.getClass();
        t8Var.x(p3Var2, ((com.tencent.mm.storage.q3) nt0.n8.b().s()).L(p3Var2), i16, true, null);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/NewBizConversationUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
