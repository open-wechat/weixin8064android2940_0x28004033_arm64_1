package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(q0 q0Var) {
        super(0);
        this.f171814d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        long j16;
        q0 q0Var = this.f171814d;
        try {
            j16 = q0Var.e0().da() ? q0Var.e0().f3() : 0L;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(q0Var.U(), "Get Uin Error:" + th6.getLocalizedMessage(), null);
            j16 = -1;
        }
        return new g1(j16);
    }
}
