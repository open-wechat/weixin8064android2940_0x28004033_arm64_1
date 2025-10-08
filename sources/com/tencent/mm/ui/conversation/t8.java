package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class t8 extends o2 {

    /* renamed from: J */
    public final HashMap f195225J;
    public final String K;

    public t8(Context context, String str, com.tencent.mm.ui.q9 q9Var) {
        super(context, q9Var);
        this.K = str;
        this.f195225J = new HashMap();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s(((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(1, null, this.K, -1));
        com.tencent.mm.ui.q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void x(com.tencent.mm.storage.p3 p3Var, boolean z16, int i16, boolean z17, View view) {
        if (p3Var == null) {
            return;
        }
        HashMap map = this.f195225J;
        u8 u8Var = (u8) map.get(p3Var.l1());
        if (u8Var == null) {
            u8Var = new u8();
            map.put(p3Var.l1(), u8Var);
        }
        if (u8Var.f195243p > 0) {
            return;
        }
        u8Var.f398993g = z16;
        u8Var.f398997n = u8Var.f398997n || p3Var.g1() > 0;
        int i17 = i16 + 1;
        u8Var.f398996m = i17;
        if (z17) {
            u8Var.f195243p = i17;
        }
        u8Var.f398995i = (int) (System.currentTimeMillis() / 1000);
        if (p3Var.V0() == u8Var.f195242o) {
            return;
        }
        u8Var.f195242o = p3Var.V0();
        com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(p3Var.l1());
        if (i8VarB6 == null || !i8VarB6.w2()) {
            return;
        }
        LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8VarB6.getMsgId(), i8VarB6.j()).f347349i;
        if (com.tencent.mm.sdk.platformtools.x8.L0(linkedList) || com.tencent.mm.sdk.platformtools.x8.K0(((rn0.q0) linkedList.get(0)).f347509e)) {
            return;
        }
        try {
            Uri uri = Uri.parse(((rn0.q0) linkedList.get(0)).f347509e);
            u8Var.f398991e = com.tencent.mm.sdk.platformtools.x8.U(uri.getQueryParameter("mid"), 0L);
            u8Var.f398992f = com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("idx"), 0);
        } catch (UnsupportedOperationException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationAdapter", "exposeLog exp %s", e16.getMessage());
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationAdapter", "exposeLog exp %s", e17.getMessage());
        }
    }
}
