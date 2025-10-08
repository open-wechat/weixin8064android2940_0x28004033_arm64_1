package m1;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class j extends a {

    /* renamed from: f, reason: collision with root package name */
    public final h f301916f;

    /* renamed from: g, reason: collision with root package name */
    public int f301917g;

    /* renamed from: h, reason: collision with root package name */
    public m f301918h;

    /* renamed from: i, reason: collision with root package name */
    public int f301919i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(h builder, int i16) {
        super(i16, builder.d());
        o.g(builder, "builder");
        this.f301916f = builder;
        this.f301917g = builder.j();
        this.f301919i = -1;
        c();
    }

    @Override // m1.a, java.util.ListIterator
    public void add(Object obj) {
        b();
        int i16 = this.f301896d;
        h hVar = this.f301916f;
        hVar.add(i16, obj);
        this.f301896d++;
        this.f301897e = hVar.d();
        this.f301917g = hVar.j();
        this.f301919i = -1;
        c();
    }

    public final void b() {
        if (this.f301917g != this.f301916f.j()) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void c() {
        h hVar = this.f301916f;
        Object[] objArr = hVar.f301911i;
        if (objArr == null) {
            this.f301918h = null;
            return;
        }
        int iD = (hVar.d() - 1) & (-32);
        int i16 = this.f301896d;
        if (i16 > iD) {
            i16 = iD;
        }
        int i17 = (hVar.f301909g / 5) + 1;
        m mVar = this.f301918h;
        if (mVar == null) {
            this.f301918h = new m(objArr, i16, iD, i17);
            return;
        }
        o.d(mVar);
        mVar.f301896d = i16;
        mVar.f301897e = iD;
        mVar.f301923f = i17;
        if (mVar.f301924g.length < i17) {
            mVar.f301924g = new Object[i17];
        }
        mVar.f301924g[0] = objArr;
        ?? r66 = i16 == iD ? 1 : 0;
        mVar.f301925h = r66;
        mVar.c(i16 - r66, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f301896d;
        this.f301919i = i16;
        m mVar = this.f301918h;
        h hVar = this.f301916f;
        if (mVar == null) {
            Object[] objArr = hVar.f301912m;
            this.f301896d = i16 + 1;
            return objArr[i16];
        }
        if (mVar.hasNext()) {
            this.f301896d++;
            return mVar.next();
        }
        Object[] objArr2 = hVar.f301912m;
        int i17 = this.f301896d;
        this.f301896d = i17 + 1;
        return objArr2[i17 - mVar.f301897e];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f301896d;
        int i17 = i16 - 1;
        this.f301919i = i17;
        m mVar = this.f301918h;
        h hVar = this.f301916f;
        if (mVar == null) {
            Object[] objArr = hVar.f301912m;
            this.f301896d = i17;
            return objArr[i17];
        }
        int i18 = mVar.f301897e;
        if (i16 <= i18) {
            this.f301896d = i17;
            return mVar.previous();
        }
        Object[] objArr2 = hVar.f301912m;
        this.f301896d = i17;
        return objArr2[i17 - i18];
    }

    @Override // m1.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        b();
        int i16 = this.f301919i;
        if (i16 == -1) {
            throw new IllegalStateException();
        }
        h hVar = this.f301916f;
        hVar.e(i16);
        int i17 = this.f301919i;
        if (i17 < this.f301896d) {
            this.f301896d = i17;
        }
        this.f301897e = hVar.d();
        this.f301917g = hVar.j();
        this.f301919i = -1;
        c();
    }

    @Override // m1.a, java.util.ListIterator
    public void set(Object obj) {
        b();
        int i16 = this.f301919i;
        if (i16 == -1) {
            throw new IllegalStateException();
        }
        h hVar = this.f301916f;
        hVar.set(i16, obj);
        this.f301917g = hVar.j();
        c();
    }
}
