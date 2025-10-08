package n1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class p extends ph5.o implements l1.c {

    /* renamed from: d, reason: collision with root package name */
    public final d f308089d;

    public p(d map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f308089d = map;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f308089d.containsKey(obj);
    }

    @Override // ph5.b
    public int d() {
        d dVar = this.f308089d;
        dVar.getClass();
        return dVar.f308070e;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new q(this.f308089d.f308069d);
    }
}
