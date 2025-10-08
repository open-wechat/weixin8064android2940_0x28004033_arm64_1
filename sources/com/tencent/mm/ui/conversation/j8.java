package com.tencent.mm.ui.conversation;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizPlaceTopChangeEvent;
import wq4.m80;
import wq4.oh5;

/* loaded from: classes7.dex */
public class j8 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f194887d;

    public j8(NewBizConversationUI newBizConversationUI) {
        this.f194887d = newBizConversationUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        NewBizConversationUI newBizConversationUI = this.f194887d;
        if (itemId == 1) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(newBizConversationUI.f194460p, true);
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "changed biz stick status failed, contact is null, talker = " + newBizConversationUI.f194460p, null);
                return;
            }
            if (d3VarN.z2()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13307, d3VarN.h1(), 1, 2, 2);
                nt0.b2.y0(newBizConversationUI.f194460p, true, true);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13307, d3VarN.h1(), 1, 1, 2);
                nt0.b2.q0(newBizConversationUI.f194460p, true, true);
            }
            BizPlaceTopChangeEvent bizPlaceTopChangeEvent = new BizPlaceTopChangeEvent();
            bizPlaceTopChangeEvent.f51352g.f214434a = d3VarN.h1();
            bizPlaceTopChangeEvent.e();
            return;
        }
        if (itemId == 2) {
            com.tencent.mm.ui.tools.u0.b(bu0.x2.Ka().g1(newBizConversationUI.f194460p), newBizConversationUI, ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(newBizConversationUI.f194460p, true), false, null, 2);
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            com.tencent.mm.ui.p3.b(newBizConversationUI, new i8(this));
            return;
        }
        String str = newBizConversationUI.f194460p;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "Delete Conversation and messages fail because username is null or nil.", null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13773, 0, Integer.valueOf(newBizConversationUI.f194455h.g1()), 0, newBizConversationUI.f194455h.l1());
        com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(str);
        m80 m80Var = new m80();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str == null ? "" : str;
        oh5Var.f406578e = true;
        m80Var.f404751d = oh5Var;
        m80Var.f404753f = i8VarR7.P0();
        ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(8, m80Var));
        newBizConversationUI.f194466v = false;
        nt0.g9.h(str, new h8(newBizConversationUI, tw4.e1.P(newBizConversationUI, newBizConversationUI.getString(R.string.yv), newBizConversationUI.getString(R.string.zq), true, true, new g8(newBizConversationUI))));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 15);
        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(str);
        bu0.x2.Ra().O0(str);
        if (p3VarP != null) {
            if (p3VarP.g2(4194304) || (d3VarN2 != null && d3VarN2.o2() && !d3VarN2.u2() && p3VarP.F0() < bu0.x2.hb())) {
                nt0.n8.e().g(new com.tencent.mm.modelsimple.d0(str, null));
            }
        }
    }
}
