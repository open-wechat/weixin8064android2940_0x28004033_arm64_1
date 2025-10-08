package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class n8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f195002d;

    /* renamed from: e */
    public final /* synthetic */ int f195003e;

    /* renamed from: f */
    public final /* synthetic */ NewBizConversationUI f195004f;

    public n8(NewBizConversationUI newBizConversationUI, boolean z16, int i16, boolean z17) {
        this.f195004f = newBizConversationUI;
        this.f195002d = z16;
        this.f195003e = i16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean z16 = this.f195002d;
        NewBizConversationUI newBizConversationUI = this.f195004f;
        if (z16) {
            newBizConversationUI.f194465u.C("NeedShowPayActionBarRedDot", false);
            newBizConversationUI.N6();
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) newBizConversationUI, 1, false);
        i1Var.f198461i = new l8(this);
        i1Var.f198469q = new m8(this);
        i1Var.u();
        return true;
    }
}
