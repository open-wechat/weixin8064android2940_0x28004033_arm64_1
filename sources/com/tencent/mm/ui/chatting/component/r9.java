package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r9 implements Runnable {

    /* renamed from: d */
    public final com.tencent.mm.storage.i8 f188043d;

    /* renamed from: e */
    public final boolean f188044e;

    /* renamed from: f */
    public final p9 f188045f;

    public r9(s9 s9Var, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, boolean z16, p9 p9Var) {
        this.f188043d = i8Var;
        this.f188044e = z16;
        this.f188045f = p9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.o0 o0VarYa = com.tencent.mm.modelimage.c2.ya();
        com.tencent.mm.storage.i8 i8Var = this.f188043d;
        boolean zX0 = o0VarYa.x0(i8Var, R.drawable.bzt, 0, -1);
        if (zX0) {
            vl1.x.f384279a.p(i8Var.getMsgId());
            if (this.f188044e) {
                ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ta(i8Var, 1);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(i8Var.getMsgId(), i8Var);
            }
            ((o30.w) ((qr.y0) bv4.n0.c(qr.y0.class))).Ka(i8Var, "GetImageComponent");
        }
        p9 p9Var = this.f188045f;
        if (p9Var != null) {
            m9 m9Var = (m9) p9Var;
            if (zX0) {
                m9Var.f187778d.f187837d.f186947d.p().post(new l9(m9Var));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.GetImageComponent", "createHdThumbDone failed, hd thumb path = " + m9Var.f187775a, null);
        }
    }
}
