package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.List;
import wq4.e24;

@ym.c(exportInterface = hx4.n0.class)
/* loaded from: classes7.dex */
public class t9 extends a implements hx4.n0 {

    /* renamed from: e */
    public final List f188104e = new ArrayList();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.groupsolitaire.GroupSolitaireComponent", "onChattingExitAnimStart", null);
        ((ArrayList) this.f188104e).clear();
    }

    public boolean i0(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var != null) {
            e24 e24VarR0 = p53.o1.f324448a.d(i8Var).f183607g;
            if (e24VarR0 == null) {
                e24VarR0 = i8Var.R0();
            }
            if (e24VarR0 != null) {
                return !((ArrayList) this.f188104e).contains(Long.valueOf(i8Var.getMsgId()));
            }
        }
        return false;
    }
}
