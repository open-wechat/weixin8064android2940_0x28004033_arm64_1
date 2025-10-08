package j1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class i4 {

    /* renamed from: a, reason: collision with root package name */
    public final j4 f275643a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f275644b;

    /* renamed from: c, reason: collision with root package name */
    public final int f275645c;

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f275646d;

    /* renamed from: e, reason: collision with root package name */
    public final int f275647e;

    /* renamed from: f, reason: collision with root package name */
    public int f275648f;

    /* renamed from: g, reason: collision with root package name */
    public int f275649g;

    /* renamed from: h, reason: collision with root package name */
    public int f275650h;

    /* renamed from: i, reason: collision with root package name */
    public int f275651i;

    /* renamed from: j, reason: collision with root package name */
    public int f275652j;

    /* renamed from: k, reason: collision with root package name */
    public int f275653k;

    public i4(j4 table) {
        kotlin.jvm.internal.o.g(table, "table");
        this.f275643a = table;
        this.f275644b = table.f275679d;
        int i16 = table.f275680e;
        this.f275645c = i16;
        this.f275646d = table.f275681f;
        this.f275647e = table.f275682g;
        this.f275649g = i16;
        this.f275650h = -1;
    }

    public final d a(int i16) {
        ArrayList arrayList = this.f275643a.f275686n;
        int iK = k4.k(arrayList, i16, this.f275645c);
        if (iK < 0) {
            d dVar = new d(i16);
            arrayList.add(-(iK + 1), dVar);
            return dVar;
        }
        Object obj = arrayList.get(iK);
        kotlin.jvm.internal.o.f(obj, "get(location)");
        return (d) obj;
    }

    public final Object b(int[] iArr, int i16) {
        int iJ;
        if (!k4.c(iArr, i16)) {
            int i17 = o.f275753a;
            return n.f275719a;
        }
        int i18 = i16 * 5;
        if (i18 >= iArr.length) {
            iJ = iArr.length;
        } else {
            iJ = k4.j(iArr[i18 + 1] >> 29) + iArr[i18 + 4];
        }
        return this.f275646d[iJ];
    }

    public final void c() {
        j4 j4Var = this.f275643a;
        j4Var.getClass();
        if (!(j4Var.f275683h > 0)) {
            throw new IllegalArgumentException("Unexpected reader close()".toString());
        }
        j4Var.f275683h--;
    }

    public final void d() {
        if (this.f275651i == 0) {
            if (!(this.f275648f == this.f275649g)) {
                throw new IllegalArgumentException("endGroup() not called at the end of a group".toString());
            }
            int i16 = (this.f275650h * 5) + 2;
            int[] iArr = this.f275644b;
            int i17 = iArr[i16];
            this.f275650h = i17;
            this.f275649g = i17 < 0 ? this.f275645c : i17 + iArr[(i17 * 5) + 3];
        }
    }

    public final Object e() {
        int i16 = this.f275648f;
        if (i16 < this.f275649g) {
            return b(this.f275644b, i16);
        }
        return 0;
    }

    public final int f() {
        int i16 = this.f275648f;
        if (i16 >= this.f275649g) {
            return 0;
        }
        return this.f275644b[i16 * 5];
    }

    public final Object g(int i16, int i17) {
        int[] iArr = this.f275644b;
        int iG = k4.g(iArr, i16);
        int i18 = i16 + 1;
        int i19 = iG + i17;
        return i19 < (i18 < this.f275645c ? iArr[(i18 * 5) + 4] : this.f275647e) ? this.f275646d[i19] : n.f275719a;
    }

    public final int h(int i16) {
        return k4.b(this.f275644b, i16);
    }

    public final boolean i(int i16) {
        return k4.d(this.f275644b, i16);
    }

    public final Object j(int i16) {
        int[] iArr = this.f275644b;
        if (!k4.d(iArr, i16)) {
            return null;
        }
        if (k4.d(iArr, i16)) {
            return this.f275646d[iArr[(i16 * 5) + 4]];
        }
        int i17 = o.f275753a;
        return n.f275719a;
    }

    public final Object k(int[] iArr, int i16) {
        int i17 = i16 * 5;
        int i18 = iArr[i17 + 1];
        if ((536870912 & i18) != 0) {
            return this.f275646d[iArr[i17 + 4] + k4.j(i18 >> 30)];
        }
        return null;
    }

    public final int l(int i16) {
        return this.f275644b[(i16 * 5) + 2];
    }

    public final void m(int i16) {
        if (!(this.f275651i == 0)) {
            throw new IllegalArgumentException("Cannot reposition while in an empty region".toString());
        }
        this.f275648f = i16;
        int[] iArr = this.f275644b;
        int i17 = this.f275645c;
        int i18 = i16 < i17 ? iArr[(i16 * 5) + 2] : -1;
        this.f275650h = i18;
        if (i18 < 0) {
            this.f275649g = i17;
        } else {
            this.f275649g = i18 + k4.b(iArr, i18);
        }
        this.f275652j = 0;
        this.f275653k = 0;
    }

    public final int n() {
        if (!(this.f275651i == 0)) {
            throw new IllegalArgumentException("Cannot skip while in an empty region".toString());
        }
        int i16 = this.f275648f;
        int[] iArr = this.f275644b;
        int iF = k4.d(iArr, i16) ? 1 : k4.f(iArr, this.f275648f);
        int i17 = this.f275648f;
        this.f275648f = i17 + k4.b(iArr, i17);
        return iF;
    }

    public final void o() {
        if (!(this.f275651i == 0)) {
            throw new IllegalArgumentException("Cannot skip the enclosing group while in an empty region".toString());
        }
        this.f275648f = this.f275649g;
    }

    public final void p() {
        if (this.f275651i <= 0) {
            int i16 = this.f275648f;
            int[] iArr = this.f275644b;
            if (!(iArr[(i16 * 5) + 2] == this.f275650h)) {
                throw new IllegalArgumentException("Invalid slot table detected".toString());
            }
            this.f275650h = i16;
            this.f275649g = iArr[(i16 * 5) + 3] + i16;
            int i17 = i16 + 1;
            this.f275648f = i17;
            this.f275652j = k4.g(iArr, i16);
            this.f275653k = i16 >= this.f275645c - 1 ? this.f275647e : iArr[(i17 * 5) + 4];
        }
    }

    public String toString() {
        return "SlotReader(current=" + this.f275648f + ", key=" + f() + ", parent=" + this.f275650h + ", end=" + this.f275649g + ')';
    }
}
