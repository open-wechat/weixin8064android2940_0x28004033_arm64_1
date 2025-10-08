package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class n0 extends th5.a implements kotlinx.coroutines.q0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f177675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f177676e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(kotlinx.coroutines.p0 p0Var, f1 f1Var, kotlin.jvm.internal.h0 h0Var) {
        super(p0Var);
        this.f177675d = f1Var;
        this.f177676e = h0Var;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        this.f177675d.f177623b.a(b.f177568u);
        if (th6 instanceof i0) {
            ((di5.l) this.f177676e.f292782d).invoke(th6);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1653L, 12L, 1L, false);
        h0 h0Var = f1.f177608e;
        m2.n("MicroMsg.WebComponent", th6, "createJsContext", new Object[0]);
    }
}
