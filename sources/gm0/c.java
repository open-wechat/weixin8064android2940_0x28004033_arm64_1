package gm0;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f254310a;

    /* renamed from: b, reason: collision with root package name */
    public final long f254311b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f254312c;

    public c(byte[] data, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f254310a = data;
        this.f254311b = j16;
        this.f254312c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f254310a, cVar.f254310a) && this.f254311b == cVar.f254311b && this.f254312c == cVar.f254312c;
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.f254310a) * 31) + Long.hashCode(this.f254311b)) * 31) + Boolean.hashCode(this.f254312c);
    }

    public String toString() {
        return "EncoderData(data=" + Arrays.toString(this.f254310a) + ", pts=" + this.f254311b + ", isEnd=" + this.f254312c + ')';
    }
}
