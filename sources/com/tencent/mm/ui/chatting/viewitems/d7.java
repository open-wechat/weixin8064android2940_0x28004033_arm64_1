package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import com.tencent.mm.autogen.mmdata.rpt.FinderEnterSharedCardStruct;
import java.util.Map;
import wq4.om2;
import wq4.pm2;

/* loaded from: classes7.dex */
public final class d7 {

    /* renamed from: a, reason: collision with root package name */
    public static final d7 f190786a = new d7();

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.ui.chatting.viewitems.d7 r11, android.app.Activity r12, com.tencent.mm.storage.i8 r13) {
        /*
            r11.getClass()
            r11 = 1
            r0 = 0
            if (r13 == 0) goto L1a
            java.lang.String r1 = r13.X1()
            if (r1 == 0) goto L1a
            int r1 = r1.length()
            if (r1 <= 0) goto L15
            r1 = r11
            goto L16
        L15:
            r1 = r0
        L16:
            if (r1 != r11) goto L1a
            r1 = r11
            goto L1b
        L1a:
            r1 = r0
        L1b:
            if (r1 == 0) goto La1
            java.lang.String r1 = r13.X1()
            rn0.q r1 = rn0.q.u(r1)
            if (r1 == 0) goto La1
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.tencent.mm.ui.transmit.MsgRetransmitUI> r3 = com.tencent.mm.ui.transmit.MsgRetransmitUI.class
            r2.<init>(r12, r3)
            java.lang.String r3 = "Retr_Msg_Id"
            long r4 = r13.getMsgId()
            r2.putExtra(r3, r4)
            java.lang.String r3 = "Retr_MsgTalker"
            java.lang.String r13 = r13.V0()
            r2.putExtra(r3, r13)
            java.lang.String r13 = "Retr_Msg_Type"
            r3 = 40
            r2.putExtra(r13, r3)
            java.lang.String r13 = "Multi_Retr"
            r2.putExtra(r13, r11)
            r13 = 0
            java.lang.String r13 = rn0.q.t(r1, r13, r13)
            java.lang.String r1 = "Retr_Msg_content"
            r2.putExtra(r1, r13)
            java.lang.String r13 = "Retr_go_to_chattingUI"
            r2.putExtra(r13, r0)
            java.lang.String r13 = "Retr_show_success_tips"
            r2.putExtra(r13, r11)
            java.lang.String r11 = "scene_from"
            r13 = 17
            r2.putExtra(r11, r13)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r11.add(r2)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r4 = r11.toArray()
            java.lang.String r5 = "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderCollection"
            java.lang.String r6 = "retransmit"
            java.lang.String r7 = "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V"
            java.lang.String r8 = "Undefined"
            java.lang.String r9 = "startActivity"
            java.lang.String r10 = "(Landroid/content/Intent;)V"
            r3 = r12
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r11 = r11.get(r0)
            android.content.Intent r11 = (android.content.Intent) r11
            r12.startActivity(r11)
            java.lang.String r1 = "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderCollection"
            java.lang.String r2 = "retransmit"
            java.lang.String r3 = "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V"
            java.lang.String r4 = "Undefined"
            java.lang.String r5 = "startActivity"
            java.lang.String r6 = "(Landroid/content/Intent;)V"
            r0 = r12
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.d7.a(com.tencent.mm.ui.chatting.viewitems.d7, android.app.Activity, com.tencent.mm.storage.i8):void");
    }

    public final Map b(com.tencent.mm.storage.i8 msg, String username) {
        om2 om2Var;
        int i16;
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(username, "username");
        rn0.q qVarU = rn0.q.u(msg.X1());
        pp2.g gVar = (pp2.g) qVarU.x(pp2.g.class);
        if (gVar == null || (om2Var = gVar.f329451b) == null) {
            return null;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(msg.V0());
        pm2 pm2Var = pm2.SingleChat;
        if (zE4) {
            username = username + '-' + msg.V0();
            pm2Var = pm2.GroupChat;
            i16 = 3;
        } else {
            i16 = 2;
        }
        return ph5.c1.j(new oh5.l("share_src_username", username), new oh5.l("collection_id", ah0.v.t(om2Var.getLong(0))), new oh5.l("share_src_scene", Integer.valueOf(pm2Var.f407480d)), new oh5.l("share_content_type", Integer.valueOf(qVarU.f347435i == 119 ? 2 : 3)), new oh5.l("longpress_fav_scene", Integer.valueOf(i16)), new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(com.tencent.mm.sdk.platformtools.a3.f181960a)));
    }

    public final void c(nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        pp2.g gVar;
        om2 om2Var;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || (gVar = (pp2.g) qVarU.x(pp2.g.class)) == null || (om2Var = gVar.f329451b) == null || om2Var.getLong(0) == 0) {
            return;
        }
        int i16 = com.tencent.mm.storage.d3.E4(msg.V0()) ? 3 : 2;
        int i17 = qVarU.f347435i;
        b32.a1 a1Var = b32.a1.f11528a;
        if (i17 == 119) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Activity activityG = ui6.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            a1Var.r(activityG, om2Var, i16);
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Activity activityG2 = ui6.g();
        kotlin.jvm.internal.o.f(activityG2, "getContext(...)");
        a1Var.l(activityG2, om2Var, i16);
    }

    public final void d(com.tencent.mm.storage.i8 msg, String username) {
        om2 om2Var;
        long j16;
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(username, "username");
        rn0.q qVarU = rn0.q.u(msg.X1());
        pp2.g gVar = (pp2.g) qVarU.x(pp2.g.class);
        if (gVar == null || (om2Var = gVar.f329451b) == null) {
            return;
        }
        if (com.tencent.mm.storage.d3.E4(msg.V0())) {
            username = username + '-' + msg.V0();
            j16 = 2;
        } else {
            j16 = 1;
        }
        long j17 = qVarU.f347435i == 119 ? 7L : 8L;
        FinderEnterSharedCardStruct finderEnterSharedCardStruct = new FinderEnterSharedCardStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderEnterSharedCardStruct.f53865d = finderEnterSharedCardStruct.b("SessionId", strYa, true);
        finderEnterSharedCardStruct.f53866e = j16;
        finderEnterSharedCardStruct.f53867f = j17;
        finderEnterSharedCardStruct.f53868g = finderEnterSharedCardStruct.b("SourceUsr", username, true);
        finderEnterSharedCardStruct.f53882u = finderEnterSharedCardStruct.b("collection_id", ah0.v.t(om2Var.getLong(0)), true);
        finderEnterSharedCardStruct.f53881t = om2Var.getInteger(13);
        finderEnterSharedCardStruct.f53883v = msg.getCreateTime();
        finderEnterSharedCardStruct.f53884w = finderEnterSharedCardStruct.b("messageid", String.valueOf(msg.P0()), true);
        finderEnterSharedCardStruct.k();
    }

    public final void e(com.tencent.mm.storage.i8 msg, String str) {
        pp2.g gVar;
        om2 om2Var;
        String username = str;
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(username, "username");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || (gVar = (pp2.g) qVarU.x(pp2.g.class)) == null || (om2Var = gVar.f329451b) == null) {
            return;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(msg.V0());
        if (zE4) {
            username = username + '-' + msg.V0();
        }
        String str2 = username;
        int i16 = zE4 ? 2 : 1;
        int i17 = qVarU.f347435i == 119 ? 7 : 8;
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        fk2.j0.f230371d.f(i16, i17, str2, null, "", om2Var.getInteger(13), str2, ah0.v.t(om2Var.getLong(0)), msg.getCreateTime(), ah0.v.t(msg.P0()));
    }
}
