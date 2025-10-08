package com.tencent.mm.ui.conversation;

import wq4.cl;
import wq4.ev4;

/* loaded from: classes7.dex */
public class o8 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f195063d;

    public o8(NewBizConversationUI newBizConversationUI) {
        this.f195063d = newBizConversationUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewBizConversationUI", "doBizStrategy callback %d/%d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 && i17 != 0) {
            return 0;
        }
        NewBizConversationUI newBizConversationUI = this.f195063d;
        boolean zL6 = NewBizConversationUI.L6(newBizConversationUI);
        cl clVar = (cl) oVar.f66621b.f66604a;
        com.tencent.mm.pluginsdk.model.c.f178957a.g(clVar.f396520p);
        boolean z16 = NewBizConversationUI.L6(newBizConversationUI) != zL6;
        ev4 ev4Var = clVar.f396511d;
        if (ev4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(ev4Var.f398531e)) {
            int iN = newBizConversationUI.f194465u.n(newBizConversationUI.O6(), 0);
            newBizConversationUI.f194465u.A("PaySubscribeEntryUrl", clVar.f396511d.f398531e);
            newBizConversationUI.f194465u.x(newBizConversationUI.O6(), clVar.f396511d.f398530d);
            if (clVar.f396518n != null) {
                try {
                    newBizConversationUI.f194465u.D(newBizConversationUI.P6(), clVar.f396518n.toByteArray());
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "encode ex %s", e16.getMessage());
                }
            } else {
                newBizConversationUI.f194465u.R(newBizConversationUI.P6());
            }
            if (iN == clVar.f396511d.f398530d ? z16 : true) {
                newBizConversationUI.N6();
            }
        }
        return 0;
    }
}
