package mj0;

/* loaded from: classes15.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f305575d;

    /* renamed from: e */
    public final /* synthetic */ f f305576e;

    /* renamed from: f */
    public final /* synthetic */ Object f305577f;

    public e(b bVar, f fVar, Object obj) {
        this.f305575d = bVar;
        this.f305576e = fVar;
        this.f305577f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f305576e;
        this.f305575d.a(fVar.b(this.f305577f, fVar.f305578a));
    }
}
