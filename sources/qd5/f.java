package qd5;

/* loaded from: classes15.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public ld5.b f335722a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f335723b = false;

    public synchronized void b(ld5.e eVar) {
        if (this.f335723b) {
            gd5.h.f("Soter.BaseSoterTask", "soter: warning: already removed the task!", new Object[0]);
            return;
        }
        e(eVar);
        m.c().e(this);
        n.a().b(new e(this, eVar));
    }

    public abstract void c();

    public abstract boolean d();

    public abstract void e(ld5.e eVar);

    public abstract void f();

    public abstract boolean g();
}
