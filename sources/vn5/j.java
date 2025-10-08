package vn5;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class j extends rn5.p {

    /* renamed from: d, reason: collision with root package name */
    public final wn5.o f385137d;

    /* renamed from: e, reason: collision with root package name */
    public final co5.c f385138e;

    /* renamed from: f, reason: collision with root package name */
    public final wn5.o f385139f;

    /* renamed from: g, reason: collision with root package name */
    public final l f385140g;

    public j(l lVar) {
        wn5.o oVar = new wn5.o();
        this.f385137d = oVar;
        co5.c cVar = new co5.c();
        this.f385138e = cVar;
        this.f385139f = new wn5.o(oVar, cVar);
        this.f385140g = lVar;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385139f.f394052e;
    }

    @Override // rn5.s
    public void c() {
        this.f385139f.c();
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        if (this.f385139f.f394052e) {
            return co5.g.f25601a;
        }
        l lVar = this.f385140g;
        h hVar = new h(this, aVar);
        wn5.o oVar = this.f385137d;
        lVar.getClass();
        c0 c0Var = new c0(zn5.m.c(hVar), oVar);
        oVar.a(c0Var);
        c0Var.f385110d.a(new z(c0Var, lVar.f385197d.submit(c0Var)));
        return c0Var;
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        if (this.f385139f.f394052e) {
            return co5.g.f25601a;
        }
        l lVar = this.f385140g;
        i iVar = new i(this, aVar);
        co5.c cVar = this.f385138e;
        lVar.getClass();
        c0 c0Var = new c0(zn5.m.c(iVar), cVar);
        cVar.a(c0Var);
        ScheduledExecutorService scheduledExecutorService = lVar.f385197d;
        c0Var.f385110d.a(new z(c0Var, j16 <= 0 ? scheduledExecutorService.submit(c0Var) : scheduledExecutorService.schedule(c0Var, j16, timeUnit)));
        return c0Var;
    }
}
