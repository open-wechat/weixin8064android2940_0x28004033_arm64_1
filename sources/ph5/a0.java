package ph5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public abstract class a0 implements Iterator, ei5.a {
    @Override // java.util.Iterator
    public Object next() {
        ji5.b bVar = (ji5.b) this;
        int i16 = bVar.f280337g;
        if (i16 != bVar.f280335e) {
            bVar.f280337g = bVar.f280334d + i16;
        } else {
            if (!bVar.f280336f) {
                throw new NoSuchElementException();
            }
            bVar.f280336f = false;
        }
        return Character.valueOf((char) i16);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
