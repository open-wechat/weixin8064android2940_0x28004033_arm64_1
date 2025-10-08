package com.tencent.mm.ui.chatting;

import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class f3 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f188519a;

    public f3(g3 g3Var, String str) {
        this.f188519a = str;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(this.f188519a);
        t2VarG.p(111);
        t2VarG.U = 256;
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().A(t2VarG);
        if (i16 == 0 && i17 == 0) {
            MsgRetransmitUI.V6(sn0.g0.ch(t2VarG.h(), t2VarG.f9977n));
        }
    }
}
