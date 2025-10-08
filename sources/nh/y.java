package nh;

/* loaded from: classes11.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f311438d;

    public y(v vVar) {
        this.f311438d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f311438d.f311399b) {
            v vVar = this.f311438d;
            if (vVar.f311400c) {
                q0 q0Var = new q0("ExplicitBg");
                vVar.f311402e = q0Var;
                q0Var.b();
            }
        }
    }
}
