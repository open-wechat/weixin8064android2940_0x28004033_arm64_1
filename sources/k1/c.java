package k1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class c implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f285526d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f285527e;

    public c(d dVar) {
        this.f285527e = dVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f285526d < this.f285527e.f285528d;
    }

    @Override // java.util.Iterator
    public Object next() {
        Object[] objArr = this.f285527e.f285529e;
        int i16 = this.f285526d;
        this.f285526d = i16 + 1;
        Object obj = objArr[i16];
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
