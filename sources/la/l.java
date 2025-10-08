package la;

import java.util.AbstractSet;

/* loaded from: classes14.dex */
public abstract class l extends AbstractSet {
    public l(c cVar) {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return z.a(this).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        return z.a(this).toArray(objArr);
    }
}
