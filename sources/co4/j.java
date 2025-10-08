package co4;

import com.tencent.mm.plugin.zero.o1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f25591d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f25591d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f25591d;
        this.f25591d = i16 + 1;
        if (i16 == 0) {
            return o1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
