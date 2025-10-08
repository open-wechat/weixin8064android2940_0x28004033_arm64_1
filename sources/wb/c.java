package wb;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
public abstract class c extends o implements Iterator {

    /* renamed from: g, reason: collision with root package name */
    public final s f390282g;

    public c(s sVar) {
        super(sVar);
        this.f390282g = sVar;
    }

    public abstract Object a(int i16);

    @Override // java.util.Iterator
    public Object next() {
        int iNextIndex = nextIndex();
        this.f390299f = iNextIndex;
        if (iNextIndex >= 0) {
            return a(iNextIndex);
        }
        throw new NoSuchElementException();
    }

    @Override // wb.o
    public final int nextIndex() {
        int i16;
        Object obj;
        int i17 = this.f390298e;
        s sVar = this.f390282g;
        if (i17 != sVar.f390277d) {
            throw new ConcurrentModificationException();
        }
        Object[] objArr = sVar.f390305i;
        int i18 = this.f390299f;
        while (true) {
            i16 = i18 - 1;
            if (i18 <= 0 || !((obj = objArr[i16]) == null || obj == s.f390303n)) {
                break;
            }
            i18 = i16;
        }
        return i16;
    }
}
