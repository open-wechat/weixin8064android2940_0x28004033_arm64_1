package nu4;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public abstract class i extends a implements b {

    /* renamed from: h, reason: collision with root package name */
    public final c f314783h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f314784i;

    public i(String str, c cVar, Object obj) {
        super(str, obj);
        this.f314784i = new AtomicInteger(0);
        this.f314783h = cVar;
    }

    @Override // nu4.b
    public void a(c cVar, Object obj) {
        f(Boolean.valueOf(!((Boolean) obj).booleanValue()));
    }

    @Override // nu4.a
    public void c(b bVar) {
        if (this.f314784i.getAndIncrement() == 0) {
            ((a) this.f314783h).b(this);
        }
    }

    @Override // nu4.a
    public void d(b bVar) {
        if (this.f314784i.decrementAndGet() == 0) {
            ((a) this.f314783h).e(this);
        }
    }
}
