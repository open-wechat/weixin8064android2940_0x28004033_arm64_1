package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ im.b f61315d;

    /* renamed from: e */
    public final /* synthetic */ q5 f61316e;

    /* renamed from: f */
    public final /* synthetic */ Context f61317f;

    /* renamed from: g */
    public final /* synthetic */ String f61318g;

    public j5(im.b bVar, q5 q5Var, Context context, String str) {
        this.f61315d = bVar;
        this.f61316e = q5Var;
        this.f61317f = context;
        this.f61318g = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationItemHolder$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        im.b bVar = this.f61315d;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(bVar.f270831d.f270834d, true);
        String strS0 = d3VarN.S0();
        String strL2 = d3VarN.l2();
        q5 q5Var = this.f61316e;
        Context context = this.f61317f;
        kotlin.jvm.internal.o.f(context, "$context");
        String str = this.f61318g;
        String userName = bVar.f270831d.f270834d;
        kotlin.jvm.internal.o.f(userName, "userName");
        String ticket = ((im.a) bVar.f270833f.get(0)).f270828e;
        kotlin.jvm.internal.o.f(ticket, "ticket");
        q5.h(q5Var, context, str, userName, strS0, strL2, false, ticket);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationItemHolder$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
