package ji5;

/* loaded from: classes10.dex */
public final class k extends i implements h {

    /* renamed from: g */
    public static final k f280349g = new k(1, 0);

    public k(int i16, int i17) {
        super(i16, i17, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ji5.h
    public /* bridge */ /* synthetic */ boolean e(Comparable comparable) {
        return k(((Number) comparable).intValue());
    }

    @Override // ji5.i
    public boolean equals(Object obj) {
        if (obj instanceof k) {
            if (!isEmpty() || !((k) obj).isEmpty()) {
                k kVar = (k) obj;
                if (this.f280342d == kVar.f280342d) {
                    if (this.f280343e == kVar.f280343e) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // ji5.i
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f280342d * 31) + this.f280343e;
    }

    @Override // ji5.i, ji5.h
    public boolean isEmpty() {
        return this.f280342d > this.f280343e;
    }

    public boolean k(int i16) {
        return this.f280342d <= i16 && i16 <= this.f280343e;
    }

    @Override // ji5.h
    /* renamed from: l */
    public Integer g() {
        return Integer.valueOf(this.f280343e);
    }

    @Override // ji5.h
    /* renamed from: m */
    public Integer h() {
        return Integer.valueOf(this.f280342d);
    }

    @Override // ji5.i
    public String toString() {
        return this.f280342d + ".." + this.f280343e;
    }
}
