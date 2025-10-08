package c70;

import com.tencent.mm.feature.performance.v4;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class y1 implements Iterator {

    /* renamed from: d */
    public int f19918d = 0;

    public y1(z1 z1Var, x1 x1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19918d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19918d;
        this.f19918d = i16 + 1;
        if (i16 == 0) {
            return v4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
