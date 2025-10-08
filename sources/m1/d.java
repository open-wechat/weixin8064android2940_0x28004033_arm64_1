package m1;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Object[] f301899f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Object[] buffer, int i16, int i17) {
        super(i16, i17);
        o.g(buffer, "buffer");
        this.f301899f = buffer;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f301896d;
        this.f301896d = i16 + 1;
        return this.f301899f[i16];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f301896d - 1;
        this.f301896d = i16;
        return this.f301899f[i16];
    }
}
