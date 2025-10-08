package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class z7 {

    /* renamed from: a, reason: collision with root package name */
    public static final z7 f193179a = new z7();

    public static final void a(z7 z7Var, Activity activity, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        z7Var.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.j()) || (qVarU = rn0.q.u(i8Var.j())) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("Retr_Msg_Type", 35);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderMemberNameCard", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderMemberNameCard", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void b(nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        pp2.h hVar;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || (hVar = (pp2.h) qVarU.x(pp2.h.class)) == null || com.tencent.mm.sdk.platformtools.x8.K0(hVar.f329463c)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_member_inlet_source", 5);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Activity activityG = ui6.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        String authorFinderUsername = hVar.f329463c;
        int i16 = com.tencent.mm.storage.d3.E4(msg.V0()) ? 3 : 2;
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Sf(activityG, intent, authorFinderUsername, i16, 3);
    }
}
