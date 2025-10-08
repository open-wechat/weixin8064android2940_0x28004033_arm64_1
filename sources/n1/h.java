package n1;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public final class h extends a {

    /* renamed from: d, reason: collision with root package name */
    public final f f308084d;

    public h(f builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f308084d = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f308084d.clear();
    }

    @Override // ph5.n
    public int d() {
        f fVar = this.f308084d;
        fVar.getClass();
        return fVar.f308079i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new i(this.f308084d);
    }
}
