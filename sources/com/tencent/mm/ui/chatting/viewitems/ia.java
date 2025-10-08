package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.wm2;

/* loaded from: classes7.dex */
public abstract class ia {

    /* renamed from: a, reason: collision with root package name */
    public static final ij0.i f191479a;

    static {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        f191479a = fVar.a();
    }

    public static void a(Activity activity, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.j()) || (qVarU = rn0.q.u(i8Var.j())) == null) {
            return;
        }
        int i16 = c(qVarU).getInteger(1) == 4 ? 25 : 21;
        Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("Retr_Msg_Type", i16);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderTopic", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderTopic", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r8, com.tencent.mm.storage.i8 r9, wq4.wm2 r10) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ia.b(android.content.Context, com.tencent.mm.storage.i8, wq4.wm2):void");
    }

    public static wm2 c(rn0.q qVar) {
        pp2.n nVar = (pp2.n) qVar.x(pp2.n.class);
        if (nVar != null) {
            return nVar.f329516b;
        }
        return null;
    }
}
