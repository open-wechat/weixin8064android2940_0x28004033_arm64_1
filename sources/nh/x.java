package nh;

/* loaded from: classes11.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f311434d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f311435e;

    public x(v vVar) {
        this.f311435e = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f311435e.f311399b) {
            v vVar = this.f311435e;
            if (!vVar.f311400c) {
                q0 q0Var = vVar.f311403f;
                if (q0Var == null) {
                    this.f311434d = 0;
                } else {
                    yg.c1 c1Var = q0Var.f311301b;
                    if (c1Var != null) {
                        c1Var.f436317i.putInt("poll_count", this.f311434d);
                    }
                    this.f311435e.f311403f.a();
                    this.f311435e.f311403f = null;
                    sg.l0.f355748g.h();
                }
                v vVar2 = this.f311435e;
                if (!vVar2.f311400c && d.f311226s) {
                    this.f311434d++;
                    q0 q0Var2 = new q0("ExplicitFgPoll");
                    vVar2.f311403f = q0Var2;
                    q0Var2.b();
                    vVar2.f311412o.f391888h.f423266f.postDelayed(this, 600000L);
                }
            }
        }
    }
}
