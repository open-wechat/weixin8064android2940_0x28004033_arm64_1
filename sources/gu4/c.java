package gu4;

import com.tencent.mm.feature.finder.live.x4;
import dz0.z6;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d */
    public int f256168d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f256168d < 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f256168d;
        this.f256168d = i16 + 1;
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
