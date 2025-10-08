package c71;

import com.tencent.mm.plugin.appbrand.app.l7;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class o0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19960d = 0;

    public o0(p0 p0Var, n0 n0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19960d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19960d;
        this.f19960d = i16 + 1;
        if (i16 == 0) {
            return l7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
