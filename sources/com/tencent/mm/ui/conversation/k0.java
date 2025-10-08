package com.tencent.mm.ui.conversation;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI f194892d;

    public k0(ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI) {
        this.f194892d = convBoxServiceConversationFmUI;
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
        ie0.a.b("com/tencent/mm/ui/conversation/ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI = this.f194892d;
        convBoxServiceConversationFmUI.conversation = (com.tencent.mm.storage.p3) convBoxServiceConversationFmUI.adapter.getItem(i16);
        com.tencent.mm.storage.p3 p3Var = convBoxServiceConversationFmUI.conversation;
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConvBoxServiceConversationFmUI", "user should not be null. position:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(convBoxServiceConversationFmUI.adapter.getCount()));
            convBoxServiceConversationFmUI.adapter.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/ui/conversation/ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(p3Var.l1(), true) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConvBoxServiceConversationFmUI", "position=%s cont is null", Integer.valueOf(i16));
            ie0.a.h(this, "com/tencent/mm/ui/conversation/ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (p3Var.P0() > 0) {
            p3Var.J1(0);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).Y(p3Var, p3Var.l1());
        }
        convBoxServiceConversationFmUI.clickStatusController.a(convBoxServiceConversationFmUI.conversation.l1(), view, new s0(view, convBoxServiceConversationFmUI.conversation.l1()));
        ((ux.o0) ((ox.r1) bv4.n0.c(ox.r1.class))).ma(p3Var.l1());
        Bundle bundle = new Bundle();
        bundle.putInt("specific_chat_from_scene", 7);
        bundle.putInt("KOpenArticleSceneFromScene", 93);
        bundle.putInt("chat_from_scene_for_group_chats", 3);
        bundle.putInt("Main_IndexInSessionList", i16);
        bundle.putInt("Main_UnreadCount", p3Var.g1());
        bundle.putInt("chat_from_scene", 0);
        convBoxServiceConversationFmUI.f194346ui.startChatting(p3Var.l1(), bundle, true);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
