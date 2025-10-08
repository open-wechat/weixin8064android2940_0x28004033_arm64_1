package j1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class n4 {

    /* renamed from: v, reason: collision with root package name */
    public static final l4 f275731v = new l4(null);

    /* renamed from: a, reason: collision with root package name */
    public final j4 f275732a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f275733b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f275734c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f275735d;

    /* renamed from: e, reason: collision with root package name */
    public int f275736e;

    /* renamed from: f, reason: collision with root package name */
    public int f275737f;

    /* renamed from: g, reason: collision with root package name */
    public int f275738g;

    /* renamed from: h, reason: collision with root package name */
    public int f275739h;

    /* renamed from: i, reason: collision with root package name */
    public int f275740i;

    /* renamed from: j, reason: collision with root package name */
    public int f275741j;

    /* renamed from: k, reason: collision with root package name */
    public int f275742k;

    /* renamed from: l, reason: collision with root package name */
    public int f275743l;

    /* renamed from: m, reason: collision with root package name */
    public int f275744m;

    /* renamed from: n, reason: collision with root package name */
    public int f275745n;

    /* renamed from: o, reason: collision with root package name */
    public final g2 f275746o;

    /* renamed from: p, reason: collision with root package name */
    public final g2 f275747p;

    /* renamed from: q, reason: collision with root package name */
    public final g2 f275748q;

    /* renamed from: r, reason: collision with root package name */
    public int f275749r;

    /* renamed from: s, reason: collision with root package name */
    public int f275750s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f275751t;

    /* renamed from: u, reason: collision with root package name */
    public d3 f275752u;

    public n4(j4 table) {
        kotlin.jvm.internal.o.g(table, "table");
        this.f275732a = table;
        int[] iArr = table.f275679d;
        this.f275733b = iArr;
        Object[] objArr = table.f275681f;
        this.f275734c = objArr;
        this.f275735d = table.f275686n;
        int i16 = table.f275680e;
        this.f275736e = i16;
        this.f275737f = (iArr.length / 5) - i16;
        this.f275738g = i16;
        int i17 = table.f275682g;
        this.f275741j = i17;
        this.f275742k = objArr.length - i17;
        this.f275743l = i16;
        this.f275746o = new g2();
        this.f275747p = new g2();
        this.f275748q = new g2();
        this.f275750s = -1;
    }

    public final boolean A(int i16, int i17) {
        boolean z16;
        boolean z17 = false;
        if (i17 <= 0) {
            return false;
        }
        ArrayList arrayList = this.f275735d;
        t(i16);
        if (!arrayList.isEmpty()) {
            int i18 = i17 + i16;
            int iE = k4.e(this.f275735d, i18, (this.f275733b.length / 5) - this.f275737f);
            if (iE >= this.f275735d.size()) {
                iE--;
            }
            int i19 = iE + 1;
            int i26 = 0;
            while (iE >= 0) {
                Object obj = this.f275735d.get(iE);
                kotlin.jvm.internal.o.f(obj, "anchors[index]");
                d dVar = (d) obj;
                int iC = c(dVar);
                if (iC < i16) {
                    break;
                }
                if (iC < i18) {
                    dVar.f275579a = Integer.MIN_VALUE;
                    if (i26 == 0) {
                        i26 = iE + 1;
                    }
                    i19 = iE;
                }
                iE--;
            }
            z16 = i19 < i26;
            if (z16) {
                this.f275735d.subList(i19, i26).clear();
            }
        } else {
            z16 = false;
        }
        this.f275736e = i16;
        this.f275737f += i17;
        int i27 = this.f275743l;
        if (i27 > i16) {
            this.f275743l = Math.max(i16, i27 - i17);
        }
        int i28 = this.f275738g;
        if (i28 >= this.f275736e) {
            this.f275738g = i28 - i17;
        }
        int i29 = this.f275750s;
        if (i29 >= 0 && k4.a(this.f275733b, m(i29))) {
            z17 = true;
        }
        if (z17) {
            K(this.f275750s);
        }
        return z16;
    }

    public final void B(int i16, int i17, int i18) {
        if (i17 > 0) {
            int i19 = this.f275742k;
            int i26 = i16 + i17;
            u(i26, i18);
            this.f275741j = i16;
            this.f275742k = i19 + i17;
            ph5.v.s(this.f275734c, null, i16, i26);
            int i27 = this.f275740i;
            if (i27 >= i16) {
                this.f275740i = i27 - i17;
            }
        }
    }

    public final Object C(int i16, Object obj) {
        int iG = G(this.f275733b, m(this.f275749r));
        int i17 = iG + i16;
        if (i17 >= iG && i17 < f(this.f275733b, m(this.f275749r + 1))) {
            int iG2 = g(i17);
            Object[] objArr = this.f275734c;
            Object obj2 = objArr[iG2];
            objArr[iG2] = obj;
            return obj2;
        }
        e1.c(("Write to an invalid slot index " + i16 + " for group " + this.f275749r).toString());
        throw null;
    }

    public final int D() {
        int iM = m(this.f275749r);
        int iB = this.f275749r + k4.b(this.f275733b, iM);
        this.f275749r = iB;
        this.f275739h = f(this.f275733b, m(iB));
        if (k4.d(this.f275733b, iM)) {
            return 1;
        }
        return k4.f(this.f275733b, iM);
    }

    public final void E() {
        int i16 = this.f275738g;
        this.f275749r = i16;
        this.f275739h = f(this.f275733b, m(i16));
    }

    public final Object F(int i16, int i17) {
        int iG = G(this.f275733b, m(i16));
        int i18 = i17 + iG;
        if (iG <= i18 && i18 < f(this.f275733b, m(i16 + 1))) {
            return this.f275734c[g(i18)];
        }
        int i19 = o.f275753a;
        return n.f275719a;
    }

    public final int G(int[] iArr, int i16) {
        if (i16 >= this.f275733b.length / 5) {
            return this.f275734c.length - this.f275742k;
        }
        int iG = k4.g(iArr, i16);
        return iG < 0 ? (this.f275734c.length - this.f275742k) + iG + 1 : iG;
    }

    public final void H() {
        if (!(this.f275744m == 0)) {
            throw new IllegalArgumentException("Key must be supplied when inserting".toString());
        }
        int i16 = o.f275753a;
        Object obj = n.f275719a;
        I(0, obj, false, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int i16, Object obj, boolean z16, Object obj2) {
        int iB;
        byte b16 = this.f275744m > 0;
        this.f275748q.b(this.f275745n);
        Object obj3 = n.f275719a;
        if (b16 == true) {
            p(1);
            int i17 = this.f275749r;
            int iM = m(i17);
            int i18 = obj != obj3 ? 1 : 0;
            int i19 = (z16 || obj2 == obj3) ? 0 : 1;
            int[] iArr = this.f275733b;
            int i26 = this.f275750s;
            int i27 = this.f275739h;
            int i28 = z16 ? 1073741824 : 0;
            int i29 = i18 != 0 ? 536870912 : 0;
            int i36 = i19 != 0 ? 268435456 : 0;
            int i37 = iM * 5;
            iArr[i37 + 0] = i16;
            iArr[i37 + 1] = i28 | i29 | i36;
            iArr[i37 + 2] = i26;
            iArr[i37 + 3] = 0;
            iArr[i37 + 4] = i27;
            this.f275740i = i27;
            int i38 = (z16 ? 1 : 0) + i18 + i19;
            if (i38 > 0) {
                q(i38, i17);
                Object[] objArr = this.f275734c;
                int i39 = this.f275739h;
                if (z16) {
                    objArr[i39] = obj2;
                    i39++;
                }
                if (i18 != 0) {
                    objArr[i39] = obj;
                    i39++;
                }
                if (i19 != 0) {
                    objArr[i39] = obj2;
                    i39++;
                }
                this.f275739h = i39;
            }
            this.f275745n = 0;
            iB = i17 + 1;
            this.f275750s = i17;
            this.f275749r = iB;
        } else {
            this.f275746o.b(this.f275750s);
            this.f275747p.b(((this.f275733b.length / 5) - this.f275737f) - this.f275738g);
            int i46 = this.f275749r;
            int iM2 = m(i46);
            if (!kotlin.jvm.internal.o.b(obj2, obj3)) {
                if (z16) {
                    L(this.f275749r, obj2);
                } else {
                    J(obj2);
                }
            }
            this.f275739h = G(this.f275733b, iM2);
            this.f275740i = f(this.f275733b, m(this.f275749r + 1));
            this.f275745n = k4.f(this.f275733b, iM2);
            this.f275750s = i46;
            this.f275749r = i46 + 1;
            iB = i46 + k4.b(this.f275733b, iM2);
        }
        this.f275738g = iB;
    }

    public final void J(Object obj) {
        int iM = m(this.f275749r);
        if (k4.c(this.f275733b, iM)) {
            this.f275734c[g(d(this.f275733b, iM))] = obj;
        } else {
            e1.c("Updating the data of a group that was not created with a data slot".toString());
            throw null;
        }
    }

    public final void K(int i16) {
        if (i16 >= 0) {
            d3 d3Var = this.f275752u;
            if (d3Var == null) {
                d3Var = new d3(null, 1, null);
                this.f275752u = d3Var;
            }
            d3Var.a(i16);
        }
    }

    public final void L(int i16, Object obj) {
        int iM = m(i16);
        int[] iArr = this.f275733b;
        if (iM < iArr.length && k4.d(iArr, iM)) {
            this.f275734c[g(f(this.f275733b, iM))] = obj;
            return;
        }
        e1.c(("Updating the node of a group at " + i16 + " that was not created with as a node group").toString());
        throw null;
    }

    public final void a(int i16) {
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException("Cannot seek backwards".toString());
        }
        if (!(this.f275744m <= 0)) {
            throw new IllegalStateException("Cannot call seek() while inserting".toString());
        }
        if (i16 == 0) {
            return;
        }
        int i17 = this.f275749r + i16;
        if (i17 >= this.f275750s && i17 <= this.f275738g) {
            this.f275749r = i17;
            int iF = f(this.f275733b, m(i17));
            this.f275739h = iF;
            this.f275740i = iF;
            return;
        }
        e1.c(("Cannot seek outside the current group (" + this.f275750s + '-' + this.f275738g + ')').toString());
        throw null;
    }

    public final d b(int i16) {
        ArrayList arrayList = this.f275735d;
        int iK = k4.k(arrayList, i16, l());
        if (iK >= 0) {
            Object obj = arrayList.get(iK);
            kotlin.jvm.internal.o.f(obj, "get(location)");
            return (d) obj;
        }
        if (i16 > this.f275736e) {
            i16 = -(l() - i16);
        }
        d dVar = new d(i16);
        arrayList.add(-(iK + 1), dVar);
        return dVar;
    }

    public final int c(d anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        int i16 = anchor.f275579a;
        return i16 < 0 ? i16 + l() : i16;
    }

    public final int d(int[] iArr, int i16) {
        return f(iArr, i16) + k4.j(iArr[(i16 * 5) + 1] >> 29);
    }

    public final void e() {
        this.f275751t = true;
        if (this.f275746o.f275615b == 0) {
            t(l());
            u(this.f275734c.length - this.f275742k, this.f275736e);
            y();
        }
        int[] groups = this.f275733b;
        int i16 = this.f275736e;
        Object[] slots = this.f275734c;
        int i17 = this.f275741j;
        ArrayList anchors = this.f275735d;
        j4 j4Var = this.f275732a;
        j4Var.getClass();
        kotlin.jvm.internal.o.g(groups, "groups");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g(anchors, "anchors");
        if (!j4Var.f275684i) {
            throw new IllegalArgumentException("Unexpected writer close()".toString());
        }
        j4Var.f275684i = false;
        j4Var.f275679d = groups;
        j4Var.f275680e = i16;
        j4Var.f275681f = slots;
        j4Var.f275682g = i17;
        j4Var.f275686n = anchors;
    }

    public final int f(int[] iArr, int i16) {
        if (i16 >= this.f275733b.length / 5) {
            return this.f275734c.length - this.f275742k;
        }
        int i17 = iArr[(i16 * 5) + 4];
        return i17 < 0 ? (this.f275734c.length - this.f275742k) + i17 + 1 : i17;
    }

    public final int g(int i16) {
        return i16 < this.f275741j ? i16 : i16 + this.f275742k;
    }

    public final int h() {
        boolean z16 = this.f275744m > 0;
        int i16 = this.f275749r;
        int i17 = this.f275738g;
        int i18 = this.f275750s;
        int iM = m(i18);
        int i19 = this.f275745n;
        int i26 = i16 - i18;
        boolean zD = k4.d(this.f275733b, iM);
        g2 g2Var = this.f275748q;
        if (z16) {
            k4.h(this.f275733b, iM, i26);
            k4.i(this.f275733b, iM, i19);
            this.f275745n = g2Var.a() + (zD ? 1 : i19);
            this.f275750s = x(this.f275733b, i18);
        } else {
            if ((i16 != i17 ? 0 : 1) == 0) {
                throw new IllegalArgumentException("Expected to be at the end of a group".toString());
            }
            int iB = k4.b(this.f275733b, iM);
            int iF = k4.f(this.f275733b, iM);
            k4.h(this.f275733b, iM, i26);
            k4.i(this.f275733b, iM, i19);
            int iA = this.f275746o.a();
            this.f275738g = ((this.f275733b.length / 5) - this.f275737f) - this.f275747p.a();
            this.f275750s = iA;
            int iX = x(this.f275733b, i18);
            int iA2 = g2Var.a();
            this.f275745n = iA2;
            if (iX == iA) {
                this.f275745n = iA2 + (zD ? 0 : i19 - iF);
            } else {
                int i27 = i26 - iB;
                int i28 = zD ? 0 : i19 - iF;
                if (i27 != 0 || i28 != 0) {
                    while (iX != 0 && iX != iA && (i28 != 0 || i27 != 0)) {
                        int iM2 = m(iX);
                        if (i27 != 0) {
                            k4.h(this.f275733b, iM2, k4.b(this.f275733b, iM2) + i27);
                        }
                        if (i28 != 0) {
                            int[] iArr = this.f275733b;
                            k4.i(iArr, iM2, k4.f(iArr, iM2) + i28);
                        }
                        if (k4.d(this.f275733b, iM2)) {
                            i28 = 0;
                        }
                        iX = x(this.f275733b, iX);
                    }
                }
                this.f275745n += i28;
            }
        }
        return i19;
    }

    public final void i() {
        int i16 = this.f275744m;
        if (!(i16 > 0)) {
            throw new IllegalStateException("Unbalanced begin/end insert".toString());
        }
        int i17 = i16 - 1;
        this.f275744m = i17;
        if (i17 == 0) {
            if (this.f275748q.f275615b == this.f275746o.f275615b) {
                this.f275738g = ((this.f275733b.length / 5) - this.f275737f) - this.f275747p.a();
            } else {
                e1.c("startGroup/endGroup mismatch while inserting".toString());
                throw null;
            }
        }
    }

    public final void j(int i16) {
        if (!(this.f275744m <= 0)) {
            throw new IllegalArgumentException("Cannot call ensureStarted() while inserting".toString());
        }
        int i17 = this.f275750s;
        if (i17 != i16) {
            if (!(i16 >= i17 && i16 < this.f275738g)) {
                throw new IllegalArgumentException(("Started group at " + i16 + " must be a subgroup of the group at " + i17).toString());
            }
            int i18 = this.f275749r;
            int i19 = this.f275739h;
            int i26 = this.f275740i;
            this.f275749r = i16;
            H();
            this.f275749r = i18;
            this.f275739h = i19;
            this.f275740i = i26;
        }
    }

    public final void k(int i16, int i17, int i18) {
        if (i16 >= this.f275736e) {
            i16 = -((l() - i16) + 2);
        }
        while (i18 < i17) {
            this.f275733b[(m(i18) * 5) + 2] = i16;
            int iB = k4.b(this.f275733b, m(i18)) + i18;
            k(i18, iB, i18 + 1);
            i18 = iB;
        }
    }

    public final int l() {
        return (this.f275733b.length / 5) - this.f275737f;
    }

    public final int m(int i16) {
        return i16 < this.f275736e ? i16 : i16 + this.f275737f;
    }

    public final int n(int i16) {
        return k4.b(this.f275733b, m(i16));
    }

    public final boolean o(int i16, int i17) {
        int length;
        int iN;
        if (i17 == this.f275750s) {
            length = this.f275738g;
        } else {
            g2 g2Var = this.f275746o;
            int i18 = g2Var.f275615b;
            if (i17 > (i18 > 0 ? g2Var.f275614a[i18 - 1] : 0)) {
                iN = n(i17);
            } else {
                int i19 = 0;
                while (true) {
                    if (i19 >= i18) {
                        i19 = -1;
                        break;
                    }
                    if (g2Var.f275614a[i19] == i17) {
                        break;
                    }
                    i19++;
                }
                if (i19 < 0) {
                    iN = n(i17);
                } else {
                    length = ((this.f275733b.length / 5) - this.f275737f) - this.f275747p.f275614a[i19];
                }
            }
            length = iN + i17;
        }
        return i16 > i17 && i16 < length;
    }

    public final void p(int i16) {
        if (i16 > 0) {
            int i17 = this.f275749r;
            t(i17);
            int i18 = this.f275736e;
            int i19 = this.f275737f;
            int[] iArr = this.f275733b;
            int length = iArr.length / 5;
            int i26 = length - i19;
            if (i19 < i16) {
                int iMax = Math.max(Math.max(length * 2, i26 + i16), 32);
                int[] iArr2 = new int[iMax * 5];
                int i27 = iMax - i26;
                ph5.v.j(iArr, iArr2, 0, 0, i18 * 5);
                ph5.v.j(iArr, iArr2, (i18 + i27) * 5, (i19 + i18) * 5, length * 5);
                this.f275733b = iArr2;
                i19 = i27;
            }
            int i28 = this.f275738g;
            if (i28 >= i18) {
                this.f275738g = i28 + i16;
            }
            int i29 = i18 + i16;
            this.f275736e = i29;
            this.f275737f = i19 - i16;
            int iF = i26 > 0 ? f(this.f275733b, m(i17 + i16)) : 0;
            int i36 = this.f275743l >= i18 ? this.f275741j : 0;
            int i37 = this.f275742k;
            int length2 = this.f275734c.length;
            if (iF > i36) {
                iF = -(((length2 - i37) - iF) + 1);
            }
            for (int i38 = i18; i38 < i29; i38++) {
                this.f275733b[(i38 * 5) + 4] = iF;
            }
            int i39 = this.f275743l;
            if (i39 >= i18) {
                this.f275743l = i39 + i16;
            }
        }
    }

    public final void q(int i16, int i17) {
        if (i16 > 0) {
            u(this.f275739h, i17);
            int i18 = this.f275741j;
            int i19 = this.f275742k;
            if (i19 < i16) {
                Object[] objArr = this.f275734c;
                int length = objArr.length;
                int i26 = length - i19;
                int iMax = Math.max(Math.max(length * 2, i26 + i16), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i27 = 0; i27 < iMax; i27++) {
                    objArr2[i27] = null;
                }
                int i28 = iMax - i26;
                ph5.v.k(objArr, objArr2, 0, 0, i18);
                ph5.v.k(objArr, objArr2, i18 + i28, i19 + i18, length);
                this.f275734c = objArr2;
                i19 = i28;
            }
            int i29 = this.f275740i;
            if (i29 >= i18) {
                this.f275740i = i29 + i16;
            }
            this.f275741j = i18 + i16;
            this.f275742k = i19 - i16;
        }
    }

    public final boolean r(int i16) {
        return k4.d(this.f275733b, m(i16));
    }

    public final List s(j4 table, int i16) {
        kotlin.jvm.internal.o.g(table, "table");
        if (!(this.f275744m > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i16 != 0 || this.f275749r != 0 || this.f275732a.f275680e != 0) {
            n4 n4VarH = table.h();
            try {
                return l4.a(f275731v, n4VarH, i16, this, true, true);
            } finally {
                n4VarH.e();
            }
        }
        int[] groups = this.f275733b;
        Object[] slots = this.f275734c;
        ArrayList anchors = this.f275735d;
        int[] iArr = table.f275679d;
        int i17 = table.f275680e;
        Object[] objArr = table.f275681f;
        int i18 = table.f275682g;
        this.f275733b = iArr;
        this.f275734c = objArr;
        this.f275735d = table.f275686n;
        this.f275736e = i17;
        this.f275737f = (iArr.length / 5) - i17;
        this.f275741j = i18;
        this.f275742k = objArr.length - i18;
        this.f275743l = i17;
        kotlin.jvm.internal.o.g(groups, "groups");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g(anchors, "anchors");
        table.f275679d = groups;
        table.f275680e = 0;
        table.f275681f = slots;
        table.f275682g = 0;
        table.f275686n = anchors;
        return this.f275735d;
    }

    public final void t(int i16) {
        int i17;
        int i18 = this.f275737f;
        int i19 = this.f275736e;
        if (i19 != i16) {
            if (!this.f275735d.isEmpty()) {
                int length = (this.f275733b.length / 5) - this.f275737f;
                if (i19 >= i16) {
                    for (int iE = k4.e(this.f275735d, i16, length); iE < this.f275735d.size(); iE++) {
                        Object obj = this.f275735d.get(iE);
                        kotlin.jvm.internal.o.f(obj, "anchors[index]");
                        d dVar = (d) obj;
                        int i26 = dVar.f275579a;
                        if (i26 < 0) {
                            break;
                        }
                        dVar.f275579a = -(length - i26);
                    }
                } else {
                    for (int iE2 = k4.e(this.f275735d, i19, length); iE2 < this.f275735d.size(); iE2++) {
                        Object obj2 = this.f275735d.get(iE2);
                        kotlin.jvm.internal.o.f(obj2, "anchors[index]");
                        d dVar2 = (d) obj2;
                        int i27 = dVar2.f275579a;
                        if (i27 >= 0 || (i17 = i27 + length) >= i16) {
                            break;
                        }
                        dVar2.f275579a = i17;
                    }
                }
            }
            if (i18 > 0) {
                int[] iArr = this.f275733b;
                int i28 = i16 * 5;
                int i29 = i18 * 5;
                int i36 = i19 * 5;
                if (i16 < i19) {
                    ph5.v.j(iArr, iArr, i29 + i28, i28, i36);
                } else {
                    ph5.v.j(iArr, iArr, i36, i36 + i29, i28 + i29);
                }
            }
            if (i16 < i19) {
                i19 = i16 + i18;
            }
            int length2 = this.f275733b.length / 5;
            e1.f(i19 < length2);
            while (i19 < length2) {
                int i37 = (i19 * 5) + 2;
                int i38 = this.f275733b[i37];
                int iL = i38 > -2 ? i38 : l() + i38 + 2;
                if (iL >= i16) {
                    iL = -((l() - iL) + 2);
                }
                if (iL != i38) {
                    this.f275733b[i37] = iL;
                }
                i19++;
                if (i19 == i16) {
                    i19 += i18;
                }
            }
        }
        this.f275736e = i16;
    }

    public String toString() {
        return "SlotWriter(current = " + this.f275749r + " end=" + this.f275738g + " size = " + l() + " gap=" + this.f275736e + '-' + (this.f275736e + this.f275737f) + ')';
    }

    public final void u(int i16, int i17) {
        int i18 = this.f275742k;
        int i19 = this.f275741j;
        int i26 = this.f275743l;
        if (i19 != i16) {
            Object[] objArr = this.f275734c;
            if (i16 < i19) {
                ph5.v.k(objArr, objArr, i16 + i18, i16, i19);
            } else {
                ph5.v.k(objArr, objArr, i19, i19 + i18, i16 + i18);
            }
            ph5.v.s(objArr, null, i16, i16 + i18);
        }
        int iMin = Math.min(i17 + 1, l());
        if (i26 != iMin) {
            int length = this.f275734c.length - i18;
            if (iMin < i26) {
                int iM = m(iMin);
                int iM2 = m(i26);
                int i27 = this.f275736e;
                while (iM < iM2) {
                    int[] iArr = this.f275733b;
                    int i28 = (iM * 5) + 4;
                    int i29 = iArr[i28];
                    if (!(i29 >= 0)) {
                        e1.c("Unexpected anchor value, expected a positive anchor".toString());
                        throw null;
                    }
                    iArr[i28] = -((length - i29) + 1);
                    iM++;
                    if (iM == i27) {
                        iM += this.f275737f;
                    }
                }
            } else {
                int iM3 = m(i26);
                int iM4 = m(iMin);
                while (iM3 < iM4) {
                    int[] iArr2 = this.f275733b;
                    int i36 = (iM3 * 5) + 4;
                    int i37 = iArr2[i36];
                    if (!(i37 < 0)) {
                        e1.c("Unexpected anchor value, expected a negative anchor".toString());
                        throw null;
                    }
                    iArr2[i36] = i37 + length + 1;
                    iM3++;
                    if (iM3 == this.f275736e) {
                        iM3 += this.f275737f;
                    }
                }
            }
            this.f275743l = iMin;
        }
        this.f275741j = i16;
    }

    public final Object v(int i16) {
        int iM = m(i16);
        if (k4.d(this.f275733b, iM)) {
            return this.f275734c[g(f(this.f275733b, iM))];
        }
        return null;
    }

    public final int w(int i16) {
        return x(this.f275733b, i16);
    }

    public final int x(int[] iArr, int i16) {
        int i17 = iArr[(m(i16) * 5) + 2];
        return i17 > -2 ? i17 : l() + i17 + 2;
    }

    public final void y() {
        boolean z16;
        d3 d3Var = this.f275752u;
        if (d3Var != null) {
            while (!d3Var.f275587a.isEmpty()) {
                int iB = d3Var.b();
                int iM = m(iB);
                int iN = iB + 1;
                int iN2 = n(iB) + iB;
                while (true) {
                    if (iN >= iN2) {
                        z16 = false;
                        break;
                    }
                    if ((this.f275733b[(m(iN) * 5) + 1] & 201326592) != 0) {
                        z16 = true;
                        break;
                    }
                    iN += n(iN);
                }
                if (k4.a(this.f275733b, iM) != z16) {
                    int[] iArr = this.f275733b;
                    int i16 = (iM * 5) + 1;
                    if (z16) {
                        iArr[i16] = iArr[i16] | 67108864;
                    } else {
                        iArr[i16] = iArr[i16] & (-67108865);
                    }
                    int iW = w(iB);
                    if (iW >= 0) {
                        d3Var.a(iW);
                    }
                }
            }
        }
    }

    public final boolean z() {
        if (!(this.f275744m == 0)) {
            throw new IllegalArgumentException("Cannot remove group while inserting".toString());
        }
        int i16 = this.f275749r;
        int i17 = this.f275739h;
        int iD = D();
        d3 d3Var = this.f275752u;
        if (d3Var != null) {
            while (true) {
                List list = d3Var.f275587a;
                if (!(!list.isEmpty()) || ((Number) ph5.n0.V(list)).intValue() < i16) {
                    break;
                }
                d3Var.b();
            }
        }
        boolean zA = A(i16, this.f275749r - i16);
        B(i17, this.f275739h - i17, i16 - 1);
        this.f275749r = i16;
        this.f275739h = i17;
        this.f275745n -= iD;
        return zA;
    }
}
