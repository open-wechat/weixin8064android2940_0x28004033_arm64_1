package q15;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f332317a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f332318b;

    /* renamed from: c, reason: collision with root package name */
    public final p15.a f332319c;

    public c(long j16, boolean z16, p15.a ext) {
        o.g(ext, "ext");
        this.f332317a = j16;
        this.f332318b = z16;
        this.f332319c = ext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f332317a == cVar.f332317a && this.f332318b == cVar.f332318b && o.b(this.f332319c, cVar.f332319c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f332317a) * 31) + Boolean.hashCode(this.f332318b)) * 31) + this.f332319c.hashCode();
    }

    public String toString() {
        return "MagicEggSendItem(sendTime=" + this.f332317a + ", clickable=" + this.f332318b + ", ext=" + this.f332319c + ')';
    }
}
