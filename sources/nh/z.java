package nh;

/* loaded from: classes11.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f311444d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f311445e;

    public z(v vVar) {
        this.f311445e = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f311445e.f311399b) {
            v vVar = this.f311445e;
            if (vVar.f311400c) {
                q0 q0Var = vVar.f311404g;
                if (q0Var == null) {
                    this.f311444d = 0;
                } else {
                    yg.c1 c1Var = q0Var.f311301b;
                    if (c1Var != null) {
                        c1Var.f436317i.putInt("poll_count", this.f311444d);
                    }
                    this.f311445e.f311404g.a();
                    this.f311445e.f311404g = null;
                    sg.l0.f355748g.h();
                }
                v vVar2 = this.f311445e;
                if (vVar2.f311400c && d.f311227t) {
                    this.f311444d++;
                    q0 q0Var2 = new q0("ExplicitBgPoll");
                    vVar2.f311404g = q0Var2;
                    q0Var2.b();
                    vVar2.f311412o.f391888h.f423266f.postDelayed(this, 1800000L);
                }
            }
        }
    }
}
