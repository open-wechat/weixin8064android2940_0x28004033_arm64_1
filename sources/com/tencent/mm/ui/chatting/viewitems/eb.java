package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class eb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190885d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f190886e;

    public eb(lb lbVar, com.tencent.mm.storage.i8 i8Var, nx4.c cVar) {
        this.f190885d = i8Var;
        this.f190886e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireFrom$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.i8 i8Var = this.f190885d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgGroupSolitatireFrom", "sourceTV click msgId:%s", Long.valueOf(i8Var.getMsgId()));
        com.tencent.mm.ui.chatting.l5.j(this.f190886e, i8Var.V0(), i8Var.getMsgId(), 1);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireFrom$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
