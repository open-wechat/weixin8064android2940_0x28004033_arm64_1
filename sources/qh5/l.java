package qh5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public final class l extends j implements Iterator, ei5.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m map) {
        super(map);
        kotlin.jvm.internal.o.g(map, "map");
    }

    @Override // java.util.Iterator
    public Object next() {
        b();
        int i16 = this.f337161e;
        m mVar = this.f337160d;
        if (i16 >= mVar.f337170i) {
            throw new NoSuchElementException();
        }
        this.f337161e = i16 + 1;
        this.f337162f = i16;
        Object[] objArr = mVar.f337166e;
        kotlin.jvm.internal.o.d(objArr);
        Object obj = objArr[this.f337162f];
        c();
        return obj;
    }
}
