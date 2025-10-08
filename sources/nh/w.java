package nh;

/* loaded from: classes11.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f311417d;

    public w(v vVar) {
        this.f311417d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f311417d.f311399b) {
            v vVar = this.f311417d;
            if (!vVar.f311400c) {
                q0 q0Var = new q0("ExplicitFg");
                vVar.f311401d = q0Var;
                q0Var.b();
            }
        }
    }
}
