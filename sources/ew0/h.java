package ew0;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f224320a;

    /* renamed from: b, reason: collision with root package name */
    public final int f224321b;

    /* renamed from: c, reason: collision with root package name */
    public long f224322c;

    public h(String filePath, int i16, long j16, int i17, kotlin.jvm.internal.i iVar) {
        j16 = (i17 & 4) != 0 ? 0L : j16;
        o.g(filePath, "filePath");
        this.f224320a = filePath;
        this.f224321b = i16;
        this.f224322c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f224320a, hVar.f224320a) && this.f224321b == hVar.f224321b && this.f224322c == hVar.f224322c;
    }

    public int hashCode() {
        return (((this.f224320a.hashCode() * 31) + Integer.hashCode(this.f224321b)) * 31) + Long.hashCode(this.f224322c);
    }

    public String toString() {
        return "FileInfo(filePath=" + this.f224320a + ", indexPos=" + this.f224321b + ", duration=" + this.f224322c + ')';
    }
}
