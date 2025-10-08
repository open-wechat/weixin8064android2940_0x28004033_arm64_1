package n1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class r extends ph5.b {

    /* renamed from: d, reason: collision with root package name */
    public final d f308090d;

    public r(d map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f308090d = map;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f308090d.containsValue(obj);
    }

    @Override // ph5.b
    public int d() {
        d dVar = this.f308090d;
        dVar.getClass();
        return dVar.f308070e;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new s(this.f308090d.f308069d);
    }
}
