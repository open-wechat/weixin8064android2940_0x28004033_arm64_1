package ji5;

/* loaded from: classes8.dex */
public final class c extends a implements h {
    static {
        new c((char) 1, (char) 0);
    }

    public c(char c16, char c17) {
        super(c16, c17, 1);
    }

    @Override // ji5.h
    public boolean e(Comparable comparable) {
        char cCharValue = ((Character) comparable).charValue();
        return kotlin.jvm.internal.o.i(this.f280331d, cCharValue) <= 0 && kotlin.jvm.internal.o.i(cCharValue, this.f280332e) <= 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f280331d == cVar.f280331d) {
                    if (this.f280332e == cVar.f280332e) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // ji5.h
    public Comparable g() {
        return Character.valueOf(this.f280332e);
    }

    @Override // ji5.h
    public Comparable h() {
        return Character.valueOf(this.f280331d);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f280331d * 31) + this.f280332e;
    }

    @Override // ji5.h
    public boolean isEmpty() {
        return kotlin.jvm.internal.o.i(this.f280331d, this.f280332e) > 0;
    }

    public String toString() {
        return this.f280331d + ".." + this.f280332e;
    }
}
