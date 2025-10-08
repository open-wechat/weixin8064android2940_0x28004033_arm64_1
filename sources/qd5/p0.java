package qd5;

/* loaded from: classes15.dex */
public class p0 extends d {

    /* renamed from: c, reason: collision with root package name */
    public final pd5.e f335773c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f335774d;

    public p0(pd5.e eVar, boolean z16) {
        this.f335773c = null;
        this.f335774d = false;
        this.f335773c = eVar;
        this.f335774d = z16;
    }

    @Override // qd5.f
    public void c() {
        h(gd5.j.a().f237615a, 1);
        n.a().c(new od5.b(new od5.c(1, "", this.f335774d, false, new n0(this), null)));
    }

    @Override // qd5.f
    public boolean d() {
        return true;
    }

    @Override // qd5.f
    public void f() {
        gd5.h.f("Soter.TaskPrepareAppSecureKey", "soter: cancelled prepare ask", new Object[0]);
        dd5.a.r();
    }

    @Override // qd5.f
    public boolean g() {
        if (!md5.d.b().d()) {
            gd5.h.f("Soter.TaskPrepareAppSecureKey", "soter: not initialized yet", new Object[0]);
            b(new ld5.c(1008));
            return true;
        }
        if (!md5.d.b().e()) {
            gd5.h.f("Soter.TaskPrepareAppSecureKey", "soter: not support soter", new Object[0]);
            b(new ld5.c(2));
            return true;
        }
        if (!dd5.a.j() || this.f335774d) {
            if (this.f335773c == null) {
                gd5.h.f("Soter.TaskPrepareAppSecureKey", "soter: it is strongly recommended that you provide a net wrapper to check and upload ASK validation from server! Please make sure you upload it later", new Object[0]);
            }
            return false;
        }
        gd5.h.c("Soter.TaskPrepareAppSecureKey", "soter: already has ask. do not need generate again", new Object[0]);
        b(new ld5.c(0, dd5.a.c()));
        return true;
    }
}
