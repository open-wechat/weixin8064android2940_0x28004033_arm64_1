package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362589d = 0;

    public t3(u3 u3Var, s3 s3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362589d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362589d;
        this.f362589d = i16 + 1;
        if (i16 == 0) {
            return f6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
