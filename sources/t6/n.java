package t6;

import coil.memory.MemoryCache$Key;

/* loaded from: classes12.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final l6.c f361707a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f361708b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f361709c;

    public n(l6.c referenceCounter, a0 strongMemoryCache, d0 weakMemoryCache) {
        kotlin.jvm.internal.o.g(referenceCounter, "referenceCounter");
        kotlin.jvm.internal.o.g(strongMemoryCache, "strongMemoryCache");
        kotlin.jvm.internal.o.g(weakMemoryCache, "weakMemoryCache");
        this.f361707a = referenceCounter;
        this.f361708b = strongMemoryCache;
        this.f361709c = weakMemoryCache;
    }

    public final r a(MemoryCache$Key memoryCache$Key) {
        if (memoryCache$Key == null) {
            return null;
        }
        r rVarB = this.f361708b.b(memoryCache$Key);
        if (rVarB == null) {
            rVarB = this.f361709c.b(memoryCache$Key);
        }
        if (rVarB != null) {
            this.f361707a.c(rVarB.getBitmap());
        }
        return rVarB;
    }
}
