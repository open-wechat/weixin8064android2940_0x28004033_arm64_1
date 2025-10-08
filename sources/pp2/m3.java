package pp2;

import com.tencent.mm.plugin.finder.storage.bd0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class m3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329512d = 0;

    public m3(n3 n3Var, l3 l3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329512d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329512d;
        this.f329512d = i16 + 1;
        if (i16 == 0) {
            return bd0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
