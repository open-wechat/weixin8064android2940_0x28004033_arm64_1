package vk5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class g0 implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f384124d;

    /* renamed from: e, reason: collision with root package name */
    public int f384125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f384126f;

    public g0(h0 h0Var) {
        this.f384126f = h0Var;
        this.f384124d = h0Var.f384131a.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f384124d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        di5.p pVar = this.f384126f.f384132b;
        int i16 = this.f384125e;
        this.f384125e = i16 + 1;
        if (i16 >= 0) {
            return pVar.invoke(Integer.valueOf(i16), this.f384124d.next());
        }
        ph5.c0.p();
        throw null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
