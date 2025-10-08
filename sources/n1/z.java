package n1;

/* loaded from: classes12.dex */
public final class z extends v {

    /* renamed from: g, reason: collision with root package name */
    public final i f308101g;

    public z(i parentIterator) {
        kotlin.jvm.internal.o.g(parentIterator, "parentIterator");
        this.f308101g = parentIterator;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f308100f + 2;
        this.f308100f = i16;
        Object[] objArr = this.f308098d;
        return new c(this.f308101g, objArr[i16 - 2], objArr[i16 - 1]);
    }
}
