package un5;

/* loaded from: classes14.dex */
public final class l extends rn5.r {

    /* renamed from: h, reason: collision with root package name */
    public final rn5.r f374475h;

    /* renamed from: i, reason: collision with root package name */
    public final tn5.e f374476i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f374477m;

    public l(rn5.r rVar, tn5.e eVar) {
        this.f374475h = rVar;
        this.f374476i = eVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        try {
            this.f374475h.a(this.f374476i.call(obj));
        } catch (Throwable th6) {
            sn5.f.b(th6);
            c();
            onError(sn5.m.a(th6, obj));
        }
    }

    @Override // rn5.m
    public void d() {
        if (this.f374477m) {
            return;
        }
        this.f374475h.d();
    }

    @Override // rn5.r
    public void h(rn5.n nVar) {
        this.f374475h.h(nVar);
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        if (this.f374477m) {
            zn5.m.a(th6);
        } else {
            this.f374477m = true;
            this.f374475h.onError(th6);
        }
    }
}
