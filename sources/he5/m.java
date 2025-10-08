package he5;

/* loaded from: classes15.dex */
public class m extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f261007e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f261008f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f261009g;

    public m(int i16, int i17, int[] iArr, byte[] bArr) {
        super(i16);
        this.f261007e = i17;
        this.f261008f = iArr;
        this.f261009g = bArr;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(m mVar) {
        int i16;
        int i17 = mVar.f261007e;
        int i18 = this.f261007e;
        if (i18 != i17) {
            return i18 - i17;
        }
        int[] iArr = this.f261008f;
        int length = iArr.length;
        int[] iArr2 = mVar.f261008f;
        int length2 = iArr2.length;
        if (length < length2) {
            i16 = -1;
        } else if (length > length2) {
            i16 = 1;
        } else {
            int i19 = 0;
            while (true) {
                if (i19 >= length) {
                    i16 = 0;
                    break;
                }
                int iF = je5.c.f(iArr[i19], iArr2[i19]);
                if (iF != 0) {
                    i16 = iF;
                    break;
                }
                i19++;
            }
        }
        return i16 != 0 ? i16 : je5.c.d(this.f261009g, mVar.f261009g);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof m) && compareTo((m) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f261007e), this.f261008f, this.f261009g);
    }
}
