package lb1;

import wq4.kn5;

/* loaded from: classes8.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f297236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k3 f297237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kn5 f297238f;

    public o2(boolean z16, k3 k3Var, kn5 kn5Var) {
        this.f297236d = z16;
        this.f297237e = k3Var;
        this.f297238f = kn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f297236d;
        k3 k3Var = this.f297237e;
        if (z16) {
            k3.d(k3Var);
        }
        k3.c(k3Var, this.f297238f.f403292d);
    }
}
