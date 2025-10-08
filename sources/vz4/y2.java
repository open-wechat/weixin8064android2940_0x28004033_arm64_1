package vz4;

/* loaded from: classes7.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f387799d;

    public y2(z2 z2Var) {
        this.f387799d = z2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z2 z2Var = this.f387799d;
        if (z2Var.f387805a.get() == null || ((nx4.c) z2Var.f387805a.get()).g() == null || ((nx4.c) z2Var.f387805a.get()).g().isFinishing()) {
            return;
        }
        ((nx4.c) z2Var.f387805a.get()).G();
    }
}
