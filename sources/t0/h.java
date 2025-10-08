package t0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final int f360053d;

    /* renamed from: e, reason: collision with root package name */
    public int f360054e;

    /* renamed from: f, reason: collision with root package name */
    public int f360055f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f360056g = false;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f360057h;

    public h(m mVar, int i16) {
        this.f360057h = mVar;
        this.f360053d = i16;
        this.f360054e = mVar.d();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f360055f < this.f360054e;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = this.f360057h.b(this.f360055f, this.f360053d);
        this.f360055f++;
        this.f360056g = true;
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f360056g) {
            throw new IllegalStateException();
        }
        int i16 = this.f360055f - 1;
        this.f360055f = i16;
        this.f360054e--;
        this.f360056g = false;
        this.f360057h.h(i16);
    }
}
