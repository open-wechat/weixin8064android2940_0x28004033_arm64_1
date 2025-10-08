package t1;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class s implements Iterable, ei5.a {

    /* renamed from: h, reason: collision with root package name */
    public static final s f360190h = new s(0, 0, 0, null);

    /* renamed from: d, reason: collision with root package name */
    public final long f360191d;

    /* renamed from: e, reason: collision with root package name */
    public final long f360192e;

    /* renamed from: f, reason: collision with root package name */
    public final int f360193f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f360194g;

    public s(long j16, long j17, int i16, int[] iArr) {
        this.f360191d = j16;
        this.f360192e = j17;
        this.f360193f = i16;
        this.f360194g = iArr;
    }

    public final s d(s bits) {
        int[] iArr;
        kotlin.jvm.internal.o.g(bits, "bits");
        s sVar = f360190h;
        if (bits == sVar) {
            return this;
        }
        if (this == sVar) {
            return sVar;
        }
        int i16 = this.f360193f;
        if (bits.f360193f == i16 && bits.f360194g == (iArr = this.f360194g)) {
            return new s(this.f360191d & (~bits.f360191d), (~bits.f360192e) & this.f360192e, i16, iArr);
        }
        Iterator it = bits.iterator();
        s sVarE = this;
        while (it.hasNext()) {
            sVarE = sVarE.e(((Number) it.next()).intValue());
        }
        return sVarE;
    }

    public final s e(int i16) {
        int[] iArr;
        int iB;
        int i17 = this.f360193f;
        int i18 = i16 - i17;
        if (i18 >= 0 && i18 < 64) {
            long j16 = 1 << i18;
            long j17 = this.f360192e;
            if ((j17 & j16) != 0) {
                return new s(this.f360191d, j17 & (~j16), i17, this.f360194g);
            }
        } else if (i18 >= 64 && i18 < 128) {
            long j18 = 1 << (i18 - 64);
            long j19 = this.f360191d;
            if ((j19 & j18) != 0) {
                return new s(j19 & (~j18), this.f360192e, i17, this.f360194g);
            }
        } else if (i18 < 0 && (iArr = this.f360194g) != null && (iB = t.b(iArr, i16)) >= 0) {
            int length = iArr.length - 1;
            if (length == 0) {
                return new s(this.f360191d, this.f360192e, this.f360193f, null);
            }
            int[] iArr2 = new int[length];
            if (iB > 0) {
                ph5.v.j(iArr, iArr2, 0, 0, iB);
            }
            if (iB < length) {
                ph5.v.j(iArr, iArr2, iB, iB + 1, length + 1);
            }
            return new s(this.f360191d, this.f360192e, this.f360193f, iArr2);
        }
        return this;
    }

    public final boolean g(int i16) {
        int[] iArr;
        int i17 = i16 - this.f360193f;
        if (i17 >= 0 && i17 < 64) {
            return ((1 << i17) & this.f360192e) != 0;
        }
        if (i17 >= 64 && i17 < 128) {
            return ((1 << (i17 - 64)) & this.f360191d) != 0;
        }
        if (i17 <= 0 && (iArr = this.f360194g) != null) {
            return t.b(iArr, i16) >= 0;
        }
        return false;
    }

    public final s h(s bits) {
        int[] iArr;
        kotlin.jvm.internal.o.g(bits, "bits");
        s sVar = f360190h;
        if (bits == sVar) {
            return this;
        }
        if (this == sVar) {
            return bits;
        }
        int i16 = this.f360193f;
        if (bits.f360193f == i16 && bits.f360194g == (iArr = this.f360194g)) {
            return new s(this.f360191d | bits.f360191d, this.f360192e | bits.f360192e, i16, iArr);
        }
        if (this.f360194g == null) {
            Iterator it = iterator();
            while (it.hasNext()) {
                bits = bits.j(((Number) it.next()).intValue());
            }
            return bits;
        }
        Iterator it5 = bits.iterator();
        s sVarJ = this;
        while (it5.hasNext()) {
            sVarJ = sVarJ.j(((Number) it5.next()).intValue());
        }
        return sVarJ;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        r rVar = new r(this, null);
        vk5.m mVar = new vk5.m();
        mVar.f384148g = uh5.f.a(rVar, mVar, mVar);
        return mVar;
    }

    public final s j(int i16) {
        long j16;
        int i17;
        int i18 = this.f360193f;
        int i19 = i16 - i18;
        long j17 = this.f360192e;
        if (i19 < 0 || i19 >= 64) {
            long j18 = this.f360191d;
            if (i19 < 64 || i19 >= 128) {
                int[] iArrP0 = this.f360194g;
                if (i19 < 128) {
                    if (iArrP0 == null) {
                        return new s(this.f360191d, this.f360192e, i18, new int[]{i16});
                    }
                    int iB = t.b(iArrP0, i16);
                    if (iB < 0) {
                        int i26 = -(iB + 1);
                        int length = iArrP0.length + 1;
                        int[] iArr = new int[length];
                        ph5.v.j(iArrP0, iArr, 0, 0, i26);
                        ph5.v.j(iArrP0, iArr, i26 + 1, i26, length - 1);
                        iArr[i26] = i16;
                        return new s(this.f360191d, this.f360192e, this.f360193f, iArr);
                    }
                } else if (!g(i16)) {
                    int i27 = ((i16 + 1) / 64) * 64;
                    int i28 = this.f360193f;
                    ArrayList arrayList = null;
                    long j19 = j18;
                    while (true) {
                        if (i28 >= i27) {
                            j16 = j17;
                            i17 = i28;
                            break;
                        }
                        if (j17 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrP0 != null) {
                                    for (int i29 : iArrP0) {
                                        arrayList.add(Integer.valueOf(i29));
                                    }
                                }
                            }
                            for (int i36 = 0; i36 < 64; i36++) {
                                if (((1 << i36) & j17) != 0) {
                                    arrayList.add(Integer.valueOf(i36 + i28));
                                }
                            }
                        }
                        if (j19 == 0) {
                            i17 = i27;
                            j16 = 0;
                            break;
                        }
                        i28 += 64;
                        j17 = j19;
                        j19 = 0;
                    }
                    if (arrayList != null) {
                        iArrP0 = ph5.n0.P0(arrayList);
                    }
                    return new s(j19, j16, i17, iArrP0).j(i16);
                }
            } else {
                long j26 = 1 << (i19 - 64);
                if ((j18 & j26) == 0) {
                    return new s(j18 | j26, this.f360192e, i18, this.f360194g);
                }
            }
        } else {
            long j27 = 1 << i19;
            if ((j17 & j27) == 0) {
                return new s(this.f360191d, j17 | j27, i18, this.f360194g);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(super.toString());
        sb6.append(" [");
        ArrayList arrayList = new ArrayList(ph5.d0.q(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append((CharSequence) "");
        int size = arrayList.size();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            Object obj = arrayList.get(i17);
            i16++;
            if (i16 > 1) {
                sb7.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb7.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb7.append(((Character) obj).charValue());
            } else {
                sb7.append((CharSequence) String.valueOf(obj));
            }
        }
        sb7.append((CharSequence) "");
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "fastJoinTo(StringBuilder\u2026form)\n        .toString()");
        sb6.append(string);
        sb6.append(']');
        return sb6.toString();
    }
}
