package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z9 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195366d;

    public z9(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f195366d = openImKefuServiceConversationFmUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI$initData$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f195366d;
        y8 y8Var = openImKefuServiceConversationFmUI.f194482g;
        com.tencent.mm.storage.p3 p3Var = y8Var != null ? (com.tencent.mm.storage.p3) y8Var.getItem(i16) : null;
        String strL1 = p3Var != null ? p3Var.l1() : null;
        if (strL1 == null || strL1.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuServiceConversationUI", "startKefuChatting username invalid, position: " + i16, null);
        }
        l9 l9Var = OpenImKefuServiceConversationUI.f194472o;
        BaseConversationUI ui6 = openImKefuServiceConversationFmUI.f194346ui;
        kotlin.jvm.internal.o.f(ui6, "ui");
        l9Var.a(ui6, p3Var != null ? p3Var.l1() : null, true, true, y9.f195331d);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI$initData$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
