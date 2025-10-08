package u81;

/* loaded from: classes8.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371401d;

    public q0(c1 c1Var) {
        this.f371401d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f371401d.f371321f;
        if (wVar != null) {
            wVar.e();
        } else {
            kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
            throw null;
        }
    }
}
