package tw;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f367308a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f367309b;

    /* renamed from: c, reason: collision with root package name */
    public int f367310c;

    public i(String key, kotlinx.coroutines.sync.d lock, int i16, int i17, kotlin.jvm.internal.i iVar) {
        lock = (i17 & 2) != 0 ? kotlinx.coroutines.sync.l.a(false, 1, null) : lock;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(lock, "lock");
        this.f367308a = key;
        this.f367309b = lock;
        this.f367310c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f367308a, iVar.f367308a) && kotlin.jvm.internal.o.b(this.f367309b, iVar.f367309b) && this.f367310c == iVar.f367310c;
    }

    public int hashCode() {
        return (((this.f367308a.hashCode() * 31) + this.f367309b.hashCode()) * 31) + Integer.hashCode(this.f367310c);
    }

    public String toString() {
        return "MutexWrap(key=" + this.f367308a + ", lock=" + this.f367309b + ", refCount=" + this.f367310c + ')';
    }
}
