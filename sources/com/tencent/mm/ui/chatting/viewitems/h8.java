package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.o15;

/* loaded from: classes7.dex */
public abstract class h8 {
    public static void a(Activity activity, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.j()) || (qVarU = rn0.q.u(i8Var.j())) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("Retr_Msg_Type", 20);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderNameCard", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderNameCard", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void b(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        pp2.h hVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (hVar = (pp2.h) qVarU.x(pp2.h.class)) == null || com.tencent.mm.sdk.platformtools.x8.K0(hVar.f329463c)) {
            return;
        }
        Intent intent = new Intent();
        if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
            intent.putExtra("report_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
            intent.putExtra("report_scene", 1);
        }
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(com.tencent.mm.storage.d3.E4(i8Var.V0()) ? 3 : 2, 3, 32, intent);
        intent.putExtra("key_enter_profile_type", 4);
        intent.putExtra("key_entrance_type", 0);
        intent.putExtra("key_from_comment_scene", 11);
        intent.putExtra("from_user", i8Var.V0());
        intent.putExtra("key_from_user_name", xc0.a.a(i8Var));
        intent.putExtra("key_ec_source", hVar.f329469i);
        intent.putExtra("finder_username", hVar.f329463c);
        intent.putExtra("key_to_user_name", xc0.a.b(i8Var));
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_user_name", hVar.f329465e);
        intent.putExtra("key_finder_teen_mode_user_id", hVar.f329463c);
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Rb(intent, i8Var, new o15());
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.t(cVar.g(), intent);
    }
}
