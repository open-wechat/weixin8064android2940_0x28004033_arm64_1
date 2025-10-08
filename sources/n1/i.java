package n1;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public final class i implements Iterator, ei5.a {

    /* renamed from: d */
    public final g f308085d;

    public i(f builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        v[] vVarArr = new v[8];
        for (int i16 = 0; i16 < 8; i16++) {
            vVarArr[i16] = new z(this);
        }
        this.f308085d = new g(builder, vVarArr);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f308085d.f308073f;
    }

    @Override // java.util.Iterator
    public Object next() {
        return (Map.Entry) this.f308085d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f308085d.remove();
    }
}
