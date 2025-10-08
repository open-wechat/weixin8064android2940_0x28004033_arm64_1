package p003if;

import m71.e;

/* loaded from: classes8.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f269696d;

    public i0(j0 j0Var) {
        this.f269696d = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j0 j0Var = this.f269696d;
        if (j0Var.f269700d.f269704a.K1.get()) {
            l0 l0Var = j0Var.f269700d;
            e eVar = l0Var.f269704a.f269646h;
            if (eVar == null || eVar.isPlaying()) {
                return;
            }
            l0Var.f269704a.K(false, true);
        }
    }
}
