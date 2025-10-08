package o71;

import com.tencent.mm.plugin.appbrand.app.m2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317015d = 0;

    public f0(g0 g0Var, e0 e0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317015d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317015d;
        this.f317015d = i16 + 1;
        if (i16 == 0) {
            return m2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
