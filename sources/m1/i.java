package m1;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class i extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Object[] f301914f;

    /* renamed from: g, reason: collision with root package name */
    public final m f301915g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Object[] root, Object[] tail, int i16, int i17, int i18) {
        super(i16, i17);
        o.g(root, "root");
        o.g(tail, "tail");
        this.f301914f = tail;
        int i19 = (i17 - 1) & (-32);
        this.f301915g = new m(root, i16 > i19 ? i19 : i16, i19, i18);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        m mVar = this.f301915g;
        if (mVar.hasNext()) {
            this.f301896d++;
            return mVar.next();
        }
        int i16 = this.f301896d;
        this.f301896d = i16 + 1;
        return this.f301914f[i16 - mVar.f301897e];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f301896d;
        m mVar = this.f301915g;
        int i17 = mVar.f301897e;
        if (i16 <= i17) {
            this.f301896d = i16 - 1;
            return mVar.previous();
        }
        int i18 = i16 - 1;
        this.f301896d = i18;
        return this.f301914f[i18 - i17];
    }
}
