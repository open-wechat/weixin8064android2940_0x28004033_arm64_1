package ph5;

import java.util.RandomAccess;

/* loaded from: classes8.dex */
public final class g extends h implements RandomAccess {

    /* renamed from: e, reason: collision with root package name */
    public final h f327401e;

    /* renamed from: f, reason: collision with root package name */
    public final int f327402f;

    /* renamed from: g, reason: collision with root package name */
    public final int f327403g;

    public g(h list, int i16, int i17) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f327401e = list;
        this.f327402f = i16;
        h.f327404d.a(i16, i17, list.d());
        this.f327403g = i17 - i16;
    }

    @Override // ph5.b
    public int d() {
        return this.f327403g;
    }

    @Override // java.util.List
    public Object get(int i16) {
        int i17 = this.f327403g;
        if (i16 >= 0 && i16 < i17) {
            return this.f327401e.get(this.f327402f + i16);
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }
}
