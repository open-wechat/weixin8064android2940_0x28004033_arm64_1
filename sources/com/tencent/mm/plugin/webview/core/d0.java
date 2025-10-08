package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171779d;

    public d0(q0 q0Var) {
        this.f171779d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f171779d;
        q0Var.c0().postUIDelayed((Runnable) ((oh5.n) q0Var.S).getValue(), 800L);
    }
}
