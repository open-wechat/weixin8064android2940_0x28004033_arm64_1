package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class mb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191773d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191774e;

    public mb(tb tbVar, com.tencent.mm.storage.i8 i8Var, nx4.c cVar) {
        this.f191773d = i8Var;
        this.f191774e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireTo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.i8 i8Var = this.f191773d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgGroupSolitatireTo", "sourceTV click msgId:%s", Long.valueOf(i8Var.getMsgId()));
        com.tencent.mm.ui.chatting.l5.j(this.f191774e, i8Var.V0(), i8Var.getMsgId(), 1);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireTo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
