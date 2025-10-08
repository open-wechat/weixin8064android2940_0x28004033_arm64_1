package s00;

import com.tencent.mm.feature.finder.live.l1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351293d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351293d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351293d;
        this.f351293d = i16 + 1;
        if (i16 == 0) {
            return l1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
