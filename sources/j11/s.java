package j11;

import com.tencent.mm.plugin.appbrand.app.a8;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f275942d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f275942d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f275942d;
        this.f275942d = i16 + 1;
        if (i16 == 0) {
            return a8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
