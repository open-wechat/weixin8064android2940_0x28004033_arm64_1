package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ boolean f190133d;

    /* renamed from: e */
    public final /* synthetic */ boolean f190134e;

    /* renamed from: f */
    public final /* synthetic */ y4 f190135f;

    /* renamed from: g */
    public final /* synthetic */ p4 f190136g;

    public s4(p4 p4Var, boolean z16, boolean z17, y4 y4Var) {
        this.f190136g = p4Var;
        this.f190133d = z16;
        this.f190134e = z17;
        this.f190135f = y4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        x4 x4VarF;
        boolean zFa = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).fa();
        p4 p4Var = this.f190136g;
        d4.q(p4Var.f189835a, "view_exp", zFa);
        if (zFa) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(182, 217);
            g4Var.u(0, p4Var.f189835a.f188446j.q().getString(R.string.b4g), false, true);
        } else {
            g4Var.f(0, p4Var.f189835a.f188446j.q().getString(R.string.b4g));
        }
        if (this.f190133d) {
            g4Var.p(1, p4Var.f189835a.f188446j.q().getString(R.string.b4e), p4Var.f189835a.f188446j.q().getString(R.string.b4d), 0);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22385, 1, Long.valueOf(System.currentTimeMillis()));
        }
        if (!this.f190134e || (x4VarF = d4.F(this.f190135f)) == null) {
            return;
        }
        g4Var.p(2, x4VarF.f193288a, x4VarF.f193289b, 0);
    }
}
