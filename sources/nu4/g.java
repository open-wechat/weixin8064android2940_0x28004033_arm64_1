package nu4;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public abstract class g extends a implements b {

    /* renamed from: h, reason: collision with root package name */
    public final c f314779h;

    /* renamed from: i, reason: collision with root package name */
    public final c f314780i;

    /* renamed from: m, reason: collision with root package name */
    public final b f314781m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicInteger f314782n;

    public g(String str, c cVar, c cVar2, Object obj) {
        super(str, obj);
        this.f314781m = new f(this);
        this.f314782n = new AtomicInteger(0);
        this.f314779h = cVar;
        this.f314780i = cVar2;
    }

    @Override // nu4.b
    public void a(c cVar, Object obj) {
        f(Boolean.valueOf(((Boolean) obj).booleanValue() && ((Boolean) ((a) this.f314780i).f314774e).booleanValue()));
    }

    @Override // nu4.a
    public void c(b bVar) {
        if (this.f314782n.getAndIncrement() == 0) {
            ((a) this.f314779h).b(this);
            ((a) this.f314780i).b(this.f314781m);
        }
    }

    @Override // nu4.a
    public void d(b bVar) {
        e(bVar);
        if (this.f314782n.decrementAndGet() == 0) {
            ((a) this.f314779h).e(this);
            ((a) this.f314780i).e(this.f314781m);
        }
    }
}
