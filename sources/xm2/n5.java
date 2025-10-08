package xm2;

import java.util.Objects;

/* loaded from: classes14.dex */
public final class n5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f425083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s5 f425084e;

    public n5(o5 o5Var, s5 s5Var) {
        this.f425083d = o5Var;
        this.f425084e = s5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o5 o5Var = this.f425083d;
        Objects.toString(o5Var);
        long j16 = o5Var.f425102e;
        if (j16 == 0) {
            return;
        }
        this.f425084e.f425170c.releaseSwapChain(j16);
        o5Var.f425102e = 0L;
        Objects.toString(o5Var);
    }
}
