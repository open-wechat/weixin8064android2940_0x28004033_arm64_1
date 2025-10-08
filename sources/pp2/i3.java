package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329487d = 0;

    public i3(j3 j3Var, h3 h3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329487d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329487d;
        this.f329487d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.finder.service.s4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
