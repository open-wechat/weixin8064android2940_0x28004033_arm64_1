package j11;

import com.tencent.mm.plugin.appbrand.appcache.f5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f275939d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f275939d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f275939d;
        this.f275939d = i16 + 1;
        if (i16 == 0) {
            return f5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
