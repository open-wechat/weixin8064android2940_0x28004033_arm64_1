package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomBindAppUI f61177d;

    public d(ChatRoomBindAppUI chatRoomBindAppUI) {
        this.f61177d = chatRoomBindAppUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ChatRoomBindAppUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r53.y2 y2Var = (r53.y2) bv4.n0.c(r53.y2.class);
        ChatRoomBindAppUI context = this.f61177d;
        r53.w2 w2Var = context.f60759e;
        kotlin.jvm.internal.o.d(w2Var);
        c cVar = new c(context);
        ((hm.s) y2Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        wq4.m7 m7Var = new wq4.m7();
        m7Var.f404720d = w2Var.f342445d;
        m7Var.f404723g = w2Var.f342448g;
        m7Var.f404721e = w2Var.f342446e;
        m7Var.f404722f = w2Var.f342447f;
        m7Var.f404724h = w2Var.f342451m;
        m7Var.f404725i = w2Var.f342450i;
        m7Var.f404726m = w2Var.f342452n;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5285;
        lVar.f66576c = "/cgi-bin/micromsg-bin/appbindchatroom";
        lVar.f66574a = m7Var;
        lVar.f66575b = new wq4.n7();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ah0.v.V(new hm.a(h0Var, context));
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new hm.c(h0Var, w2Var, cVar, context));
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ChatRoomBindAppUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
