package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f342376d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342376d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342376d;
        this.f342376d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.messenger.foundation.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
