package oh5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class d0 implements Collection, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final short[] f319894d;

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
        if (!(obj instanceof b0)) {
            return false;
        }
        short s16 = ((b0) obj).f319890d;
        short[] sArr = this.f319894d;
        kotlin.jvm.internal.o.g(sArr, "<this>");
        int length = sArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = -1;
                break;
            }
            if (s16 == sArr[i16]) {
                break;
            }
            i16++;
        }
        return i16 >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean containsAll(java.util.Collection r8) {
        /*
            r7 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L4a
        L12:
            java.util.Iterator r8 = r8.iterator()
        L16:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r8.next()
            boolean r2 = r0 instanceof oh5.b0
            r3 = 0
            if (r2 == 0) goto L46
            oh5.b0 r0 = (oh5.b0) r0
            short r0 = r0.f319890d
            java.lang.String r2 = "<this>"
            short[] r4 = r7.f319894d
            kotlin.jvm.internal.o.g(r4, r2)
            int r2 = r4.length
            r5 = r3
        L32:
            if (r5 >= r2) goto L3c
            short r6 = r4[r5]
            if (r0 != r6) goto L39
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L32
        L3c:
            r5 = -1
        L3d:
            if (r5 < 0) goto L41
            r0 = r1
            goto L42
        L41:
            r0 = r3
        L42:
            if (r0 == 0) goto L46
            r0 = r1
            goto L47
        L46:
            r0 = r3
        L47:
            if (r0 != 0) goto L16
            r1 = r3
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oh5.d0.containsAll(java.util.Collection):boolean");
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj instanceof d0) {
            return kotlin.jvm.internal.o.b(this.f319894d, ((d0) obj).f319894d);
        }
        return false;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return Arrays.hashCode(this.f319894d);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f319894d.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new c0(this.f319894d);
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
        return this.f319894d.length;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    public String toString() {
        return "UShortArray(storage=" + Arrays.toString(this.f319894d) + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
