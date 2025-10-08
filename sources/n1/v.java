package n1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public abstract class v implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f308098d;

    /* renamed from: e, reason: collision with root package name */
    public int f308099e;

    /* renamed from: f, reason: collision with root package name */
    public int f308100f;

    public v() {
        u uVar = u.f308093e;
        this.f308098d = u.f308093e.f308097d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f308100f < this.f308099e;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
