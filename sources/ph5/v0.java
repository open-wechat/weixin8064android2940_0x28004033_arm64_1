package ph5;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class v0 implements Iterable, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f327448d;

    public v0(di5.a iteratorFactory) {
        kotlin.jvm.internal.o.g(iteratorFactory, "iteratorFactory");
        this.f327448d = iteratorFactory;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new w0((Iterator) this.f327448d.invoke());
    }
}
