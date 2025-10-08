package re3;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public long f344634a;

    /* renamed from: b, reason: collision with root package name */
    public Thread f344635b;

    /* renamed from: c, reason: collision with root package name */
    public final int f344636c;

    /* renamed from: d, reason: collision with root package name */
    public int f344637d;

    public c(long j16, Thread thread, int i16) {
        this.f344634a = j16;
        this.f344635b = thread;
        this.f344636c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f344634a == cVar.f344634a && o.b(this.f344635b, cVar.f344635b) && this.f344636c == cVar.f344636c;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f344634a) * 31;
        Thread thread = this.f344635b;
        return ((iHashCode + (thread == null ? 0 : thread.hashCode())) * 31) + Integer.hashCode(this.f344636c);
    }

    public String toString() {
        return "CheckInfo(time=" + this.f344634a + ", thread=" + this.f344635b + ", type=" + this.f344636c + ')';
    }
}
