package ae5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class k extends be5.a {

    /* renamed from: b, reason: collision with root package name */
    public volatile int f2766b;

    public k(int i16) {
        this.f2766b = i16;
    }

    @Override // be5.b
    public boolean b(h hVar) {
        return this.f2766b >= hVar.f2762b.f2760c.get();
    }

    @Override // be5.b
    public long d(h hVar, TimeUnit timeUnit) {
        return -1L;
    }
}
