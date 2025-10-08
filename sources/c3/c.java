package c3;

/* loaded from: classes12.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f19276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19277b;

    public c(int i16, int i17) {
        this.f19276a = i16;
        this.f19277b = i17;
    }

    @Override // c3.d
    public void a(f buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        int i16 = 0;
        for (int i17 = 0; i17 < this.f19276a; i17++) {
            i16++;
            int i18 = buffer.f19286b;
            if (i18 > i16) {
                if (Character.isHighSurrogate(buffer.b((i18 - i16) + (-1))) && Character.isLowSurrogate(buffer.b(buffer.f19286b - i16))) {
                    i16++;
                }
            }
            if (i16 == buffer.f19286b) {
                break;
            }
        }
        int i19 = 0;
        for (int i26 = 0; i26 < this.f19277b; i26++) {
            i19++;
            if (buffer.f19287c + i19 < buffer.c()) {
                if (Character.isHighSurrogate(buffer.b((buffer.f19287c + i19) + (-1))) && Character.isLowSurrogate(buffer.b(buffer.f19287c + i19))) {
                    i19++;
                }
            }
            if (buffer.f19287c + i19 == buffer.c()) {
                break;
            }
        }
        int i27 = buffer.f19287c;
        buffer.a(i27, i19 + i27);
        int i28 = buffer.f19286b;
        buffer.a(i28 - i16, i28);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f19276a == cVar.f19276a && this.f19277b == cVar.f19277b;
    }

    public int hashCode() {
        return (this.f19276a * 31) + this.f19277b;
    }

    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.f19276a + ", lengthAfterCursor=" + this.f19277b + ')';
    }
}
