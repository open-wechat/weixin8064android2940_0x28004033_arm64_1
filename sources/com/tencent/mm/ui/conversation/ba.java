package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class ba implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f194588d;

    public ba(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f194588d = openImKefuServiceConversationFmUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f194588d;
        y8 y8Var = openImKefuServiceConversationFmUI.f194482g;
        openImKefuServiceConversationFmUI.f194484i = y8Var != null ? (com.tencent.mm.storage.p3) y8Var.getItem(i16) : null;
        com.tencent.mm.storage.p3 p3Var = openImKefuServiceConversationFmUI.f194484i;
        String strL1 = p3Var != null ? p3Var.l1() : null;
        if (strL1 == null) {
            strL1 = "";
        }
        openImKefuServiceConversationFmUI.f194483h = strL1;
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI2 = this.f194588d;
        o55.r rVar = openImKefuServiceConversationFmUI2.f194486n;
        if (rVar != null) {
            rVar.g(view, i16, j16, openImKefuServiceConversationFmUI2, openImKefuServiceConversationFmUI2.f194490r, openImKefuServiceConversationFmUI2.f194487o, openImKefuServiceConversationFmUI2.f194488p);
        }
        com.tencent.mm.ui.report.e0.a(5, openImKefuServiceConversationFmUI.f194483h, openImKefuServiceConversationFmUI.f194484i);
        return true;
    }
}
