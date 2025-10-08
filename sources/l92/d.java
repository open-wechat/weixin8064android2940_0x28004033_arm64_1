package l92;

import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f296825a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296826b;

    /* renamed from: c, reason: collision with root package name */
    public final float f296827c;

    public d(LinkedList dataList, int i16, float f16) {
        o.g(dataList, "dataList");
        this.f296825a = dataList;
        this.f296826b = i16;
        this.f296827c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f296825a, dVar.f296825a) && this.f296826b == dVar.f296826b && Float.compare(this.f296827c, dVar.f296827c) == 0;
    }

    public int hashCode() {
        return (((this.f296825a.hashCode() * 31) + Integer.hashCode(this.f296826b)) * 31) + Float.hashCode(this.f296827c);
    }

    public String toString() {
        return "FinderLiveMicSeiData(dataList=" + this.f296825a + ", mode=" + this.f296826b + ", anchorVideoRate=" + this.f296827c + ')';
    }
}
