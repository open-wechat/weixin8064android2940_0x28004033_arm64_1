package m00;

import com.tencent.mm.feature.finder.live.e5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f301620d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f301620d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f301620d;
        this.f301620d = i16 + 1;
        if (i16 == 0) {
            return e5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
