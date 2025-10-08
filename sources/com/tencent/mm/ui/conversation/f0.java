package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class f0 implements r53.z3 {
    @Override // r53.z3
    public void d0(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.storage.p3 p3Var, boolean z16, s53.d0 d0Var) {
        if (d0Var == null || p3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(p3Var.l1())) {
            return;
        }
        String str = d0Var.f351945b;
        if (!"insert".equals(str) && !"update".equals(str)) {
            "delete".equals(str);
            return;
        }
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String strL1 = p3Var.l1();
        ((hw.a) iVar).getClass();
        if (nt0.s1.y(strL1)) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().getClass();
            ((k05.c) ((iw.j) bv4.n0.c(iw.j.class))).Ca(p3Var, true, !"conversationboxservice".equals(p3Var.Z0()));
        }
    }

    @Override // r53.z3
    public void j(com.tencent.mm.storage.i8 i8Var, s53.d0 d0Var, boolean[] zArr) {
    }

    @Override // r53.z3
    public void r0(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.storage.p3 p3Var, boolean z16, s53.d0 d0Var) {
        if (z16) {
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String strL1 = p3Var.l1();
            ((hw.a) iVar).getClass();
            if (nt0.s1.y(strL1)) {
                p3Var.W1("conversationboxservice");
            }
        }
    }
}
