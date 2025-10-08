package j1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class m4 implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f275716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n4 f275718f;

    public m4(int i16, int i17, n4 n4Var) {
        this.f275717e = i17;
        this.f275718f = n4Var;
        this.f275716d = i16;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f275716d < this.f275717e;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            return null;
        }
        n4 n4Var = this.f275718f;
        Object[] objArr = n4Var.f275734c;
        int i16 = this.f275716d;
        this.f275716d = i16 + 1;
        return objArr[n4Var.g(i16)];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
