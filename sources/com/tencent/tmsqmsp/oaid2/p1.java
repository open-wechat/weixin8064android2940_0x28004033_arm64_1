package com.tencent.tmsqmsp.oaid2;

/* loaded from: classes15.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f202252d;

    public p1(n0 n0Var) {
        this.f202252d = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n0 n0Var = this.f202252d;
        try {
            if (m0.a()) {
                if (n0Var.f202232b != null) {
                    n0Var.f202232b.onResult(true, "", m0.a(n0Var.f202231a));
                }
            } else if (n0Var.f202232b != null) {
                n0Var.f202232b.onResult(false, "", "");
            }
        } catch (Throwable unused) {
            if (n0Var.f202232b != null) {
                n0Var.f202232b.onResult(false, "", "");
            }
        }
    }
}
