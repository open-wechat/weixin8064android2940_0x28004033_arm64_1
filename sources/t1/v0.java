package t1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class v0 {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f360203d;

    /* renamed from: e, reason: collision with root package name */
    public final Iterator f360204e;

    /* renamed from: f, reason: collision with root package name */
    public int f360205f;

    /* renamed from: g, reason: collision with root package name */
    public Map.Entry f360206g;

    /* renamed from: h, reason: collision with root package name */
    public Map.Entry f360207h;

    public v0(l0 map, Iterator iterator) {
        kotlin.jvm.internal.o.g(map, "map");
        kotlin.jvm.internal.o.g(iterator, "iterator");
        this.f360203d = map;
        this.f360204e = iterator;
        this.f360205f = map.b().f360153d;
        b();
    }

    public final void b() {
        this.f360206g = this.f360207h;
        Iterator it = this.f360204e;
        this.f360207h = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public final boolean hasNext() {
        return this.f360207h != null;
    }

    public final void remove() {
        l0 l0Var = this.f360203d;
        if (l0Var.b().f360153d != this.f360205f) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f360206g;
        if (entry == null) {
            throw new IllegalStateException();
        }
        l0Var.remove(entry.getKey());
        this.f360206g = null;
        this.f360205f = l0Var.b().f360153d;
    }
}
