package ji5;

import ph5.x0;

/* loaded from: classes8.dex */
public class i implements Iterable, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f280342d;

    /* renamed from: e, reason: collision with root package name */
    public final int f280343e;

    /* renamed from: f, reason: collision with root package name */
    public final int f280344f;

    public i(int i16, int i17, int i18) {
        if (i18 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i18 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f280342d = i16;
        this.f280343e = xh5.b.a(i16, i17, i18);
        this.f280344f = i18;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            if (!isEmpty() || !((i) obj).isEmpty()) {
                i iVar = (i) obj;
                if (this.f280342d != iVar.f280342d || this.f280343e != iVar.f280343e || this.f280344f != iVar.f280344f) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f280342d * 31) + this.f280343e) * 31) + this.f280344f;
    }

    public boolean isEmpty() {
        int i16 = this.f280344f;
        int i17 = this.f280343e;
        int i18 = this.f280342d;
        if (i16 > 0) {
            if (i18 > i17) {
                return true;
            }
        } else if (i18 < i17) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public x0 iterator() {
        return new j(this.f280342d, this.f280343e, this.f280344f);
    }

    public String toString() {
        StringBuilder sb6;
        int i16 = this.f280343e;
        int i17 = this.f280342d;
        int i18 = this.f280344f;
        if (i18 > 0) {
            sb6 = new StringBuilder();
            sb6.append(i17);
            sb6.append("..");
            sb6.append(i16);
            sb6.append(" step ");
            sb6.append(i18);
        } else {
            sb6 = new StringBuilder();
            sb6.append(i17);
            sb6.append(" downTo ");
            sb6.append(i16);
            sb6.append(" step ");
            sb6.append(-i18);
        }
        return sb6.toString();
    }
}
