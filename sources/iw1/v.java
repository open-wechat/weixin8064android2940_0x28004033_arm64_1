package iw1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f274788d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f274788d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f274788d;
        this.f274788d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.expt.pageflow.m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
