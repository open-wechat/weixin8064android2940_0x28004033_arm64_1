package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.AllRemindMsgUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class na implements com.tencent.mm.pluginsdk.ui.span.x {

    /* renamed from: a, reason: collision with root package name */
    public final nx4.c f189784a;

    public na(nx4.c cVar) {
        this.f189784a = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111 A[FALL_THROUGH] */
    @Override // com.tencent.mm.pluginsdk.ui.span.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(xp4.l3 r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.na.a(xp4.l3):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    @Override // com.tencent.mm.pluginsdk.ui.span.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(xp4.l3 r28) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.na.b(xp4.l3):java.lang.Object");
    }

    public final String c(com.tencent.mm.storage.i8 i8Var) {
        int iT;
        rn0.q qVarU;
        int i16;
        if (i8Var.a3() || i8Var.t2()) {
            String strJ = i8Var.j();
            return (com.tencent.mm.storage.d3.E4(i8Var.V0()) && i8Var.J0() == 0 && (iT = nt0.g9.t(strJ)) != -1) ? strJ.substring(iT + 1).trim() : strJ;
        }
        if ((i8Var.J2() || i8Var.T2()) && (qVarU = rn0.q.u(i8Var.X1())) != null && ((i16 = qVarU.f347435i) == 53 || i16 == 57)) {
            return qVarU.f347423f;
        }
        String strK6 = AllRemindMsgUI.K6(this.f189784a.g(), i8Var.V0(), i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMChattingSpanClickCallback", "[getRemindTitle] msgId:%s type:%s title:%s", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i8Var.getType()), strK6);
        return strK6;
    }

    public final void d(Activity activity, com.tencent.mm.storage.d3 d3Var, int i16, xp4.l3 l3Var, int i17) {
        if (nt0.b2.X() && ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && i16 != 14 && i16 != 30) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).n9(activity, activity.getString(R.string.jtx));
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ((com.tencent.mm.storage.d3.d4(d3Var.h1()) || nt0.b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? SayHiWithSnsPermissionUI.class : SayHiWithSnsPermissionUI3.class));
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("Contact_Nick", d3Var.S0());
        intent.putExtra("Contact_RemarkName", d3Var.F0());
        intent.putExtra("Contact_IsForceVerifyFriend", true);
        intent.putExtra("Contact_Scene", i16);
        intent.putExtra("Contact_Source_Add", 184);
        intent.putExtra("key_force_use_contact_label", true);
        intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", false);
        intent.putExtra("AntispamTicket", "");
        intent.putExtra("sayhi_verify_add_errcode", i17);
        com.tencent.mm.storage.i8 i8Var = l3Var.f426050o;
        if (i8Var != null) {
            intent.putExtra("key_msg_id", i8Var.getMsgId());
            intent.putExtra("key_msg_talker", l3Var.f426050o.V0());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/MMChattingSpanClickCallback", "gotoSayHiPage", "(Landroid/app/Activity;Lcom/tencent/mm/storage/Contact;ILcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/MMChattingSpanClickCallback", "gotoSayHiPage", "(Landroid/app/Activity;Lcom/tencent/mm/storage/Contact;ILcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void e(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.ui.chatting.view.u uVar = new com.tencent.mm.ui.chatting.view.u(this.f189784a.g(), (i8Var.a3() || i8Var.t2() || i8Var.T2() || i8Var.J2()) ? c(i8Var) : "");
        uVar.f190398e = new pa(this, uVar, i8Var);
        uVar.show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 0L, 1L, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMChattingSpanClickCallback", "performScheduleRemindMenu", null);
    }
}
