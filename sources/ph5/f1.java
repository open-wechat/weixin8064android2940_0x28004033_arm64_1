package ph5;

import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes8.dex */
public final class f1 extends h implements RandomAccess {

    /* renamed from: e, reason: collision with root package name */
    public final List f327398e;

    /* renamed from: f, reason: collision with root package name */
    public int f327399f;

    /* renamed from: g, reason: collision with root package name */
    public int f327400g;

    public f1(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f327398e = list;
    }

    @Override // ph5.b
    public int d() {
        return this.f327400g;
    }

    @Override // java.util.List
    public Object get(int i16) {
        int i17 = this.f327400g;
        if (i16 >= 0 && i16 < i17) {
            return this.f327398e.get(this.f327399f + i16);
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }
}
