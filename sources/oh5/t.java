package oh5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class t implements Collection, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f319921d;

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        return ph5.z.C(this.f319921d, ((r) obj).f319918d);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsAll(java.util.Collection r5) {
        /*
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L37
        L12:
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r5.next()
            boolean r2 = r0 instanceof oh5.r
            r3 = 0
            if (r2 == 0) goto L33
            oh5.r r0 = (oh5.r) r0
            byte r0 = r0.f319918d
            byte[] r2 = r4.f319921d
            boolean r0 = ph5.z.C(r2, r0)
            if (r0 == 0) goto L33
            r0 = r1
            goto L34
        L33:
            r0 = r3
        L34:
            if (r0 != 0) goto L16
            r1 = r3
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oh5.t.containsAll(java.util.Collection):boolean");
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj instanceof t) {
            return kotlin.jvm.internal.o.b(this.f319921d, ((t) obj).f319921d);
        }
        return false;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return Arrays.hashCode(this.f319921d);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f319921d.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new s(this.f319921d);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public int size() {
        return this.f319921d.length;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    public String toString() {
        return "UByteArray(storage=" + Arrays.toString(this.f319921d) + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
