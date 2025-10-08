package t1;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public final class x0 extends v0 implements Iterator, ei5.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(l0 map, Iterator iterator) {
        super(map, iterator);
        kotlin.jvm.internal.o.g(map, "map");
        kotlin.jvm.internal.o.g(iterator, "iterator");
    }

    @Override // java.util.Iterator
    public Object next() {
        Map.Entry entry = this.f360207h;
        if (entry == null) {
            throw new IllegalStateException();
        }
        b();
        return entry.getValue();
    }
}
