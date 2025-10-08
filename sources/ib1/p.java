package ib1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f269133d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f269133d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f269133d;
        this.f269133d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.task.checkdemo.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
