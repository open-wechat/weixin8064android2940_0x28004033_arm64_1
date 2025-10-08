package com.tencent.mm.wallet_core.model;

/* loaded from: classes10.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JumpRemind$2 f200546d;

    public h0(JumpRemind$2 jumpRemind$2) {
        this.f200546d = jumpRemind$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0 p0Var = this.f200546d.f200488d;
        if (p0Var.f200613i) {
            return;
        }
        p0Var.f200613i = true;
        p0Var.f200612h.onUrlCancel();
    }
}
