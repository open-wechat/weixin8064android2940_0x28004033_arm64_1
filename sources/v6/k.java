package v6;

import coil.memory.MemoryCache$Key;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final MemoryCache$Key f379206a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f379207b;

    /* renamed from: c, reason: collision with root package name */
    public final o6.d f379208c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f379209d;

    public k(MemoryCache$Key memoryCache$Key, boolean z16, o6.d dataSource, boolean z17) {
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        this.f379206a = memoryCache$Key;
        this.f379207b = z16;
        this.f379208c = dataSource;
        this.f379209d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f379206a, kVar.f379206a) && this.f379207b == kVar.f379207b && this.f379208c == kVar.f379208c && this.f379209d == kVar.f379209d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        MemoryCache$Key memoryCache$Key = this.f379206a;
        int iHashCode = (memoryCache$Key == null ? 0 : memoryCache$Key.hashCode()) * 31;
        boolean z16 = this.f379207b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int iHashCode2 = (((iHashCode + i16) * 31) + this.f379208c.hashCode()) * 31;
        boolean z17 = this.f379209d;
        return iHashCode2 + (z17 ? 1 : z17 ? 1 : 0);
    }

    public String toString() {
        return "Metadata(memoryCacheKey=" + this.f379206a + ", isSampled=" + this.f379207b + ", dataSource=" + this.f379208c + ", isPlaceholderMemoryCacheKeyPresent=" + this.f379209d + ')';
    }
}
