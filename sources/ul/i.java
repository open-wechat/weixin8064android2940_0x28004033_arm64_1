package ul;

import com.tencent.mm.modelimage.b1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f373958d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373958d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f373958d;
        this.f373958d = i16 + 1;
        if (i16 == 0) {
            return b1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
