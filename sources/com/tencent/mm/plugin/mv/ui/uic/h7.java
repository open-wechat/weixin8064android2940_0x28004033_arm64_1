package com.tencent.mm.plugin.mv.ui.uic;

import wq4.i72;

/* loaded from: classes9.dex */
public final class h7 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q7 f142374a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i72 f142375b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142376c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f142377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f142378e;

    public h7(q7 q7Var, i72 i72Var, xa3.u uVar, int i16, n0 n0Var) {
        this.f142374a = q7Var;
        this.f142375b = i72Var;
        this.f142376c = uVar;
        this.f142377d = i16;
        this.f142378e = n0Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) {
        n0 n0Var;
        int i16;
        int i17 = this.f142377d;
        q7 q7Var = this.f142374a;
        xa3.j0 j0Var = xa3.j0.f421921a;
        n0 n0Var2 = this.f142378e;
        if (z16) {
            n0Var = n0Var2;
            i16 = 3;
            j0Var.f(q7Var.getActivity(), this.f142375b, this.f142376c, 2, 1, i17 == 3 ? 5 : 3, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var2.D3(), (576 & 256) != 0 ? 1 : n0Var2.B3(), (576 & 512) != 0 ? "" : n0Var2.C3(), (576 & 1024) != 0 ? 2 : n0Var2.E);
        } else {
            n0Var = n0Var2;
            i16 = 3;
        }
        if (z17) {
            j0Var.f(q7Var.getActivity(), this.f142375b, this.f142376c, 2, 3, i17 == i16 ? 5 : i16, (576 & 64) != 0 ? 2 : 0, (576 & 128) != 0 ? 1 : n0Var.D3(), (576 & 256) != 0 ? 1 : n0Var.B3(), (576 & 512) != 0 ? "" : n0Var.C3(), (576 & 1024) != 0 ? 2 : n0Var.E);
        }
    }
}
