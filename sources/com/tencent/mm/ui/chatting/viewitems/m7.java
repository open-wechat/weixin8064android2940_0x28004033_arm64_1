package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.List;
import wq4.o15;
import wq4.sm2;
import wq4.um2;

/* loaded from: classes7.dex */
public abstract class m7 {
    public static void a(h7 h7Var, List list, um2 um2Var) {
        sm2 sm2Var = (sm2) list.get(0);
        int i16 = h7Var.f191368l;
        float f16 = i16;
        int i17 = (int) ((f16 * 4.0f) / 3.0f);
        if (i16 > ((int) ((sm2Var.getFloat(4) * f16) / sm2Var.getFloat(3)))) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h7Var.f191360d.getLayoutParams();
            layoutParams.width = i17;
            layoutParams.height = i16;
            h7Var.f191360d.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = h7Var.f191376t.getLayoutParams();
            layoutParams2.width = i17;
            layoutParams2.height = i16;
            h7Var.f191376t.setLayoutParams(layoutParams2);
            return;
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) h7Var.f191360d.getLayoutParams();
        layoutParams3.width = i16;
        layoutParams3.height = i17;
        h7Var.f191360d.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = h7Var.f191376t.getLayoutParams();
        layoutParams4.width = i16;
        layoutParams4.height = i17;
        h7Var.f191376t.setLayoutParams(layoutParams4);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.app.Activity r14, com.tencent.mm.storage.i8 r15) {
        /*
            java.lang.String r0 = r15.X1()
            rn0.q r0 = rn0.q.u(r0)
            if (r0 == 0) goto Le5
            java.lang.Class<pp2.i> r1 = pp2.i.class
            rn0.h r1 = r0.x(r1)
            pp2.i r1 = (pp2.i) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L59
            wq4.qm2 r4 = new wq4.qm2
            r4.<init>()
            java.lang.String r5 = r15.V0()
            boolean r5 = com.tencent.mm.storage.d3.E4(r5)
            r6 = 2
            r7 = 3
            if (r5 == 0) goto L2f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r4.set(r7, r5)
            goto L36
        L2f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r4.set(r7, r5)
        L36:
            wq4.um2 r5 = r1.f329481b
            r7 = 30
            r5.set(r7, r4)
            wq4.um2 r4 = r1.f329481b
            r5 = 31
            int r4 = r4.getInteger(r5)
            if (r4 != r6) goto L4a
            r1 = r2
            r4 = r3
            goto L5b
        L4a:
            wq4.um2 r1 = r1.f329481b
            r4 = 25
            int r1 = r1.getInteger(r4)
            r1 = r1 & 4
            if (r1 <= 0) goto L59
            r4 = r2
            r1 = r3
            goto L5b
        L59:
            r1 = r3
            r4 = r1
        L5b:
            android.content.Intent r5 = new android.content.Intent
            java.lang.Class<com.tencent.mm.ui.transmit.MsgRetransmitUI> r6 = com.tencent.mm.ui.transmit.MsgRetransmitUI.class
            r5.<init>(r14, r6)
            java.lang.String r6 = "Retr_Msg_Id"
            long r7 = r15.getMsgId()
            r5.putExtra(r6, r7)
            java.lang.String r6 = "Retr_MsgTalker"
            java.lang.String r15 = r15.V0()
            r5.putExtra(r6, r15)
            java.lang.String r15 = "Retr_Msg_Type"
            if (r1 == 0) goto L7e
            r1 = 42
            r5.putExtra(r15, r1)
            goto L8b
        L7e:
            if (r4 == 0) goto L86
            r1 = 36
            r5.putExtra(r15, r1)
            goto L8b
        L86:
            r1 = 18
            r5.putExtra(r15, r1)
        L8b:
            java.lang.String r15 = "Multi_Retr"
            r5.putExtra(r15, r2)
            r15 = 0
            java.lang.String r15 = rn0.q.t(r0, r15, r15)
            java.lang.String r0 = "Retr_Msg_content"
            r5.putExtra(r0, r15)
            java.lang.String r15 = "Retr_go_to_chattingUI"
            r5.putExtra(r15, r3)
            java.lang.String r15 = "Retr_show_success_tips"
            r5.putExtra(r15, r2)
            java.lang.String r15 = "scene_from"
            r0 = 17
            r5.putExtra(r15, r0)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r15.add(r5)
            java.util.Collections.reverse(r15)
            java.lang.Object[] r7 = r15.toArray()
            java.lang.String r8 = "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed"
            java.lang.String r9 = "retransmit"
            java.lang.String r10 = "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V"
            java.lang.String r11 = "Undefined"
            java.lang.String r12 = "startActivity"
            java.lang.String r13 = "(Landroid/content/Intent;)V"
            r6 = r14
            ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r15 = r15.get(r3)
            android.content.Intent r15 = (android.content.Intent) r15
            r14.startActivity(r15)
            java.lang.String r1 = "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed"
            java.lang.String r2 = "retransmit"
            java.lang.String r3 = "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V"
            java.lang.String r4 = "Undefined"
            java.lang.String r5 = "startActivity"
            java.lang.String r6 = "(Landroid/content/Intent;)V"
            r0 = r14
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.m7.b(android.app.Activity, com.tencent.mm.storage.i8):void");
    }

    public static void c(View view, nx4.c cVar, pp2.i iVar, Intent intent, boolean z16, boolean z17, com.tencent.mm.storage.i8 i8Var) {
        Activity activityG = cVar.g();
        intent.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(((f12.m2) ((pp2.w9) bv4.n0.c(pp2.w9.class))).c(iVar.f329481b), null, null));
        intent.putExtra("KEY_FINDER_FORWARD_SOURCE", iVar.f329481b.getString(22));
        intent.putExtra("KEY_FINDER_MSG_ID", i8Var.getMsgId());
        intent.putExtra("KEY_FINDER_SHARE_SUC_TIME", i8Var.getCreateTime());
        intent.putExtra("KEY_FINDER_MSG_TALKER", i8Var.V0());
        if (z17) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
        }
        intent.putExtra("key_finder_teen_mode_check", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
        intent.putExtra("key_finder_teen_mode_user_name", iVar.g());
        intent.putExtra("key_finder_teen_mode_user_id", iVar.f329481b.getString(1));
        intent.putExtra("KEY_INTENT_ENTER_ITEM_ID", ah0.v.Y(iVar.f329481b.getString(0)));
        ((z22.u) ((a32.e) bv4.n0.c(a32.e.class))).Na(intent, view, 280L);
        pp2.y9 y9Var = (pp2.y9) bv4.n0.c(pp2.y9.class);
        o15 o15Var = new o15();
        o15Var.set(0, Long.valueOf(ah0.v.Y(iVar.f329481b.getString(0))));
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Rb(intent, i8Var, o15Var);
        wi2.o oVar = (wi2.o) y9Var;
        boolean zAa = oVar.aa();
        b32.a1 a1Var = b32.a1.f11528a;
        int i16 = 58;
        if (!zAa || !oVar.da()) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                i16 = 3;
            } else if (!com.tencent.mm.storage.d3.g4(i8Var.V0())) {
                i16 = 2;
            }
            ((dz0.w6) f5Var).Rb(i16, 2, 25, intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            a1Var.v(activityG, intent, -1, true);
            return;
        }
        pp2.f5 f5Var2 = (pp2.f5) bv4.n0.c(pp2.f5.class);
        if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
            i16 = 3;
        } else if (!com.tencent.mm.storage.d3.g4(i8Var.V0())) {
            i16 = 2;
        }
        ((dz0.w6) f5Var2).Rb(i16, 2, 20, intent);
        intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
        intent.putExtra("KEY_OBJECT_ID", ah0.v.Y(iVar.f329481b.getString(0)));
        intent.putExtra("KEY_OBJECT_NONCE_ID", iVar.f329481b.getString(8));
        intent.putExtra("FROM_SCENE_KEY", 6);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        a1Var.y(activityG, intent);
    }
}
