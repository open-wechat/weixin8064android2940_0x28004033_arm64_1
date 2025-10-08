package va5;

import java.util.List;

/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f380707a;

    /* renamed from: b, reason: collision with root package name */
    public final List f380708b;

    public i(int i16, List tiles) {
        kotlin.jvm.internal.o.g(tiles, "tiles");
        this.f380707a = i16;
        this.f380708b = tiles;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f380707a == iVar.f380707a && kotlin.jvm.internal.o.b(this.f380708b, iVar.f380708b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f380707a) * 31) + this.f380708b.hashCode();
    }

    public String toString() {
        return "SamplingTiles(sampleSize=" + this.f380707a + ", tiles=" + this.f380708b + ')';
    }
}
