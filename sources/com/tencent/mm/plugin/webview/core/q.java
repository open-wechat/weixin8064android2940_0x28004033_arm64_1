package com.tencent.mm.plugin.webview.core;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(q0 q0Var) {
        super(0);
        this.f171878d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f171878d;
        kotlin.jvm.internal.o.e(q0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.permission.AuthCallback<com.tencent.mm.protocal.protobuf.GetA8KeyResp>");
        return new com.tencent.mm.plugin.webview.permission.r(new WeakReference(q0Var));
    }
}
