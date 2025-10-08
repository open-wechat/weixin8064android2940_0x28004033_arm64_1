package t1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class u0 extends v0 implements Iterator, ei5.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(l0 map, Iterator iterator) {
        super(map, iterator);
        kotlin.jvm.internal.o.g(map, "map");
        kotlin.jvm.internal.o.g(iterator, "iterator");
    }

    @Override // java.util.Iterator
    public Object next() {
        b();
        if (this.f360206g != null) {
            return new t0(this);
        }
        throw new IllegalStateException();
    }
}
