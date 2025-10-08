package q2;

import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class q implements ListIterator, ei5.a {

    /* renamed from: d */
    public int f332457d;

    /* renamed from: e */
    public final int f332458e;

    /* renamed from: f */
    public final int f332459f;

    /* renamed from: g */
    public final /* synthetic */ s f332460g;

    public q(s sVar, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this(sVar, (i19 & 1) != 0 ? 0 : i16, (i19 & 2) != 0 ? 0 : i17, (i19 & 4) != 0 ? sVar.f332467g : i18);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f332457d < this.f332459f;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f332457d > this.f332458e;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        Object[] objArr = this.f332460g.f332464d;
        int i16 = this.f332457d;
        this.f332457d = i16 + 1;
        return objArr[i16];
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f332457d - this.f332458e;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        Object[] objArr = this.f332460g.f332464d;
        int i16 = this.f332457d - 1;
        this.f332457d = i16;
        return objArr[i16];
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return (this.f332457d - this.f332458e) - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public q(s sVar, int i16, int i17, int i18) {
        this.f332460g = sVar;
        this.f332457d = i16;
        this.f332458e = i17;
        this.f332459f = i18;
    }
}
