package vz1;

import com.tencent.mm.plugin.fav.ui.aa;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class o0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387405d = 0;

    public o0(p0 p0Var, n0 n0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387405d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387405d;
        this.f387405d = i16 + 1;
        if (i16 == 0) {
            return aa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
