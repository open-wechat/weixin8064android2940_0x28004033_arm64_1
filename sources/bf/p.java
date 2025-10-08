package bf;

/* loaded from: classes8.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o0 f14969d;

    public p(o0 o0Var) {
        this.f14969d = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c2 c2Var = this.f14969d.f14946f;
        if (c2Var != null) {
            if (c2Var != null) {
                c2Var.f();
            } else {
                kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
                throw null;
            }
        }
    }
}
