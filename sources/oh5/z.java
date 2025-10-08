package oh5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class z implements Collection, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final long[] f319929d;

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
        if (!(obj instanceof x)) {
            return false;
        }
        long j16 = ((x) obj).f319926d;
        long[] jArr = this.f319929d;
        kotlin.jvm.internal.o.g(jArr, "<this>");
        int length = jArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = -1;
                break;
            }
            if (j16 == jArr[i16]) {
                break;
            }
            i16++;
        }
        return i16 >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsAll(java.util.Collection r10) {
        /*
            r9 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r0 = r10
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L4c
        L12:
            java.util.Iterator r10 = r10.iterator()
        L16:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r10.next()
            boolean r2 = r0 instanceof oh5.x
            r3 = 0
            if (r2 == 0) goto L48
            oh5.x r0 = (oh5.x) r0
            long r4 = r0.f319926d
            java.lang.String r0 = "<this>"
            long[] r2 = r9.f319929d
            kotlin.jvm.internal.o.g(r2, r0)
            int r0 = r2.length
            r6 = r3
        L32:
            if (r6 >= r0) goto L3e
            r7 = r2[r6]
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 != 0) goto L3b
            goto L3f
        L3b:
            int r6 = r6 + 1
            goto L32
        L3e:
            r6 = -1
        L3f:
            if (r6 < 0) goto L43
            r0 = r1
            goto L44
        L43:
            r0 = r3
        L44:
            if (r0 == 0) goto L48
            r0 = r1
            goto L49
        L48:
            r0 = r3
        L49:
            if (r0 != 0) goto L16
            r1 = r3
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oh5.z.containsAll(java.util.Collection):boolean");
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj instanceof z) {
            return kotlin.jvm.internal.o.b(this.f319929d, ((z) obj).f319929d);
        }
        return false;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return Arrays.hashCode(this.f319929d);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f319929d.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new y(this.f319929d);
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
        return this.f319929d.length;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    public String toString() {
        return "ULongArray(storage=" + Arrays.toString(this.f319929d) + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
