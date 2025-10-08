package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;

/* loaded from: classes.dex */
public final class u2 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f163246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f163247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f163248c;

    public u2(w2 w2Var, kotlin.jvm.internal.g0 g0Var, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f163246a = w2Var;
        this.f163247b = g0Var;
        this.f163248c = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        long j16 = this.f163247b.f292780d;
        w2 w2Var = this.f163246a;
        w2Var.f163270f = j16;
        w2Var.f163272h.set(3, Long.valueOf(j16));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.r.f11603a.e(w2Var.f163268d, w2Var.f163269e, w2Var.f163270f);
        ((FinderTeenModeLimitVM) ((yp2.c) d05.u.f207372a.e(pp2.f5.class).c(yp2.c.class))).K3(w2Var.f163272h, "selectTeenModeContent");
        w2Var.B3();
        this.f163248c.z();
    }
}
