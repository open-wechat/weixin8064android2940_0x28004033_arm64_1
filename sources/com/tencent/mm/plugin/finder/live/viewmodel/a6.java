package com.tencent.mm.plugin.finder.live.viewmodel;

import nt0.kc;

/* loaded from: classes9.dex */
public final class a6 implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b6 f110486a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f110487b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f110488c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110489d;

    public a6(b6 b6Var, long j16, di5.l lVar, kotlin.jvm.internal.c0 c0Var) {
        this.f110486a = b6Var;
        this.f110487b = j16;
        this.f110488c = lVar;
        this.f110489d = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).rf("168", this.f110486a.E3(Boolean.TRUE, Long.valueOf(kc.c() - this.f110487b)));
        this.f110488c.invoke(Boolean.valueOf(this.f110489d.f292771d));
    }
}
