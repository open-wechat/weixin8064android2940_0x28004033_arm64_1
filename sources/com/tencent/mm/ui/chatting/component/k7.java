package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class k7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f187649d;

    public k7(l7 l7Var) {
        this.f187649d = l7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j7 j7Var = new j7(this);
        l7 l7Var = this.f187649d;
        if ((l7Var.f186947d.o() instanceof View) && (((View) l7Var.f186947d.o()).getParent() instanceof View)) {
            ((View) ((View) l7Var.f186947d.o()).getParent()).setOnDragListener(j7Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "mChattingContext.getListView() null!", null);
        }
        ChatFooter chatFooter = ((n8) ((hx4.k0) l7Var.f186947d.f315255c.a(hx4.k0.class))).f187816e;
        if (chatFooter == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "chatFooter null!", null);
        } else {
            chatFooter.setOnDragListener(j7Var);
            chatFooter.setEditTextOnDragListener(j7Var);
        }
    }
}
