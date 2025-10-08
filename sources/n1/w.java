package n1;

/* loaded from: classes12.dex */
public final class w extends v {
    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f308100f + 2;
        this.f308100f = i16;
        Object[] objArr = this.f308098d;
        return new b(objArr[i16 - 2], objArr[i16 - 1]);
    }
}
