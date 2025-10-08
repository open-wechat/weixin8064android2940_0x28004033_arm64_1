package com.tencent.mm.ui.conversation;

import android.view.MenuItem;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;

/* loaded from: classes7.dex */
public class q0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ r0 f195108d;

    public q0(r0 r0Var) {
        this.f195108d = r0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, IllegalArgumentException {
        int itemId = menuItem.getItemId();
        r0 r0Var = this.f195108d;
        if (itemId == 1) {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).V(r0Var.f195162d.talker);
            j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
            ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI = r0Var.f195162d;
            ((i50.a) vVar).ma(true, convBoxServiceConversationFmUI.talker, true);
            p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
            String str = convBoxServiceConversationFmUI.talker;
            ((o90.e) jVar).getClass();
            com.tencent.mm.modelsimple.h1.M(str, 13);
            return;
        }
        if (itemId != 2) {
            if (itemId == 3) {
                com.tencent.mm.ui.p3.b(r0Var.f195162d.thisActivity(), new n0(this));
                return;
            } else {
                if (itemId != 4) {
                    return;
                }
                p0 p0Var = new p0(this);
                String str2 = r0Var.f195162d.talker;
                ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI2 = r0Var.f195162d;
                u1.c(str2, convBoxServiceConversationFmUI2.appbrandMessageLV.getContext(), convBoxServiceConversationFmUI2.conversation, true, p0Var, null, true, false);
                return;
            }
        }
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).d0(r0Var.f195162d.talker);
        ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI3 = r0Var.f195162d;
        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).i(convBoxServiceConversationFmUI3.talker);
        p90.j jVar2 = (p90.j) bv4.n0.c(p90.j.class);
        String str3 = convBoxServiceConversationFmUI3.talker;
        ((o90.e) jVar2).getClass();
        com.tencent.mm.modelsimple.h1.M(str3, 1);
        ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).ma(true, convBoxServiceConversationFmUI3.talker, false);
        com.tencent.mm.modelgetchatroommsg.f.d().b(convBoxServiceConversationFmUI3.talker);
        ((ux.o0) ((ox.r1) bv4.n0.c(ox.r1.class))).ma(convBoxServiceConversationFmUI3.talker);
    }
}
