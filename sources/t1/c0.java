package t1;

import java.util.Set;

/* loaded from: classes12.dex */
public abstract class c0 implements Set, ei5.g {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f360119d;

    public c0(l0 map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f360119d = map;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f360119d.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f360119d.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f360119d.size();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
