package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes7.dex */
public class f8 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f194795d;

    public f8(NewBizConversationUI newBizConversationUI) {
        this.f194795d = newBizConversationUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        NewBizConversationUI newBizConversationUI = this.f194795d;
        newBizConversationUI.f194455h = (com.tencent.mm.storage.p3) newBizConversationUI.f194454g.getItem(i16);
        newBizConversationUI.f194460p = newBizConversationUI.f194455h.l1();
        NewBizConversationUI newBizConversationUI2 = this.f194795d;
        newBizConversationUI2.f194456i.g(view, i16, j16, newBizConversationUI2, newBizConversationUI2.f194467w, newBizConversationUI2.f194462r, newBizConversationUI2.f194463s);
        return true;
    }
}
