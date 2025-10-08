package s00;

import com.tencent.mm.feature.finder.live.g5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351304d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351304d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351304d;
        this.f351304d = i16 + 1;
        if (i16 == 0) {
            return g5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
