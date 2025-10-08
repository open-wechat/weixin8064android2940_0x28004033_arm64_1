package bv4;

import com.tencent.mm.feature.finder.live.x4;
import dz0.z6;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d */
    public int f18383d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18383d < 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f18383d;
        this.f18383d = i16 + 1;
        if (i16 == 0) {
            return z6.INSTANCE;
        }
        if (i16 == 1) {
            return x4.INSTANCE;
        }
        if (i16 == 2) {
            return vf2.m.INSTANCE;
        }
        if (i16 == 3) {
            return u12.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 4");
    }
}
