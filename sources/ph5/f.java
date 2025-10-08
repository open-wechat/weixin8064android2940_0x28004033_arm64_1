package ph5;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public class f extends e implements ListIterator {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f327397f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, int i16) {
        super(hVar);
        this.f327397f = hVar;
        int iD = hVar.d();
        if (i16 >= 0 && i16 <= iD) {
            this.f327395d = i16;
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + iD);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f327395d > 0;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f327395d;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f327395d - 1;
        this.f327395d = i16;
        return this.f327397f.get(i16);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f327395d - 1;
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
