package com.unionpay;

/* loaded from: classes6.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f204698d;

    /* renamed from: e */
    public final /* synthetic */ String f204699e;

    /* renamed from: f */
    public final /* synthetic */ b0 f204700f;

    public v(b bVar, a0 a0Var, String str, b0 b0Var) {
        this.f204698d = a0Var;
        this.f204699e = str;
        this.f204700f = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f204698d;
        if (a0Var != null) {
            a0Var.a(this.f204699e, this.f204700f);
        }
    }
}
