package un5;

/* loaded from: classes14.dex */
public final class e extends bo5.c {

    /* renamed from: g, reason: collision with root package name */
    public static final rn5.m f374456g = new a();

    /* renamed from: e, reason: collision with root package name */
    public final d f374457e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f374458f;

    public e(d dVar) {
        super(new c(dVar));
        this.f374457e = dVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        boolean z16 = this.f374458f;
        d dVar = this.f374457e;
        if (z16) {
            ((rn5.m) dVar.get()).a(obj);
            return;
        }
        dVar.f374453g.getClass();
        if (obj == null) {
            obj = j.f374472c;
        }
        j(obj);
    }

    @Override // rn5.m
    public void d() {
        boolean z16 = this.f374458f;
        d dVar = this.f374457e;
        if (z16) {
            ((rn5.m) dVar.get()).d();
        } else {
            dVar.f374453g.getClass();
            j(j.f374471b);
        }
    }

    public final void j(Object obj) {
        synchronized (this.f374457e.f374450d) {
            this.f374457e.f374452f.add(obj);
            if (this.f374457e.get() != null) {
                d dVar = this.f374457e;
                if (!dVar.f374451e) {
                    this.f374458f = true;
                    dVar.f374451e = true;
                }
            }
        }
        if (!this.f374458f) {
            return;
        }
        while (true) {
            Object objPoll = this.f374457e.f374452f.poll();
            if (objPoll == null) {
                return;
            }
            d dVar2 = this.f374457e;
            dVar2.f374453g.a((rn5.m) dVar2.get(), objPoll);
        }
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        boolean z16 = this.f374458f;
        d dVar = this.f374457e;
        if (z16) {
            ((rn5.m) dVar.get()).onError(th6);
        } else {
            dVar.f374453g.getClass();
            j(new i(th6));
        }
    }
}
