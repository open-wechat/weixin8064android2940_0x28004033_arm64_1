package co4;

import com.tencent.mm.plugin.messenger.foundation.f2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f25588d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f25588d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f25588d;
        this.f25588d = i16 + 1;
        if (i16 == 0) {
            return f2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
