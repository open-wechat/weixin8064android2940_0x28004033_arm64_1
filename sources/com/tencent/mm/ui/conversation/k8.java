package com.tencent.mm.ui.conversation;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class k8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f194907d;

    public k8(NewBizConversationUI newBizConversationUI) {
        this.f194907d = newBizConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (!com.tencent.mm.plugin.websearch.o1.g(0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "fts h5 template not avail", null);
            return true;
        }
        ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, new c8(this));
        return true;
    }
}
