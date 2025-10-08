package c3;

/* loaded from: classes12.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f19272a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19273b;

    public b(int i16, int i17) {
        this.f19272a = i16;
        this.f19273b = i17;
    }

    @Override // c3.d
    public void a(f buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        int i16 = buffer.f19287c;
        buffer.a(i16, Math.min(this.f19273b + i16, buffer.c()));
        buffer.a(Math.max(0, buffer.f19286b - this.f19272a), buffer.f19286b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f19272a == bVar.f19272a && this.f19273b == bVar.f19273b;
    }

    public int hashCode() {
        return (this.f19272a * 31) + this.f19273b;
    }

    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.f19272a + ", lengthAfterCursor=" + this.f19273b + ')';
    }
}
