package s00;

import com.tencent.mm.feature.finder.live.q1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351298d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351298d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351298d;
        this.f351298d = i16 + 1;
        if (i16 == 0) {
            return q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
