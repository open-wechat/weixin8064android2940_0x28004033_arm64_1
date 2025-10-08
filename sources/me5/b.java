package me5;

/* loaded from: classes13.dex */
public class b implements Cloneable {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f304616g = new int[0];

    /* renamed from: d, reason: collision with root package name */
    public int[] f304617d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f304618e;

    /* renamed from: f, reason: collision with root package name */
    public int f304619f;

    public b() {
        this(10);
    }

    public void a(int i16, int i17) {
        int i18 = this.f304619f;
        if (i18 != 0 && i16 <= this.f304617d[i18 - 1]) {
            g(i16, i17);
            return;
        }
        this.f304617d = b(this.f304617d, i18, i16);
        this.f304618e = b(this.f304618e, this.f304619f, i17);
        this.f304619f++;
    }

    public final int[] b(int[] iArr, int i16, int i17) {
        if (i16 > iArr.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + iArr.length + " currentSize: " + i16);
        }
        if (i16 + 1 > iArr.length) {
            int[] iArr2 = new int[i16 <= 4 ? 8 : (i16 >> 1) + i16];
            System.arraycopy(iArr, 0, iArr2, 0, i16);
            iArr = iArr2;
        }
        iArr[i16] = i17;
        return iArr;
    }

    public final int c(int[] iArr, int i16, int i17) {
        int i18 = i16 - 1;
        int i19 = 0;
        while (i19 <= i18) {
            int i26 = (i19 + i18) >>> 1;
            int i27 = iArr[i26];
            if (i27 < i17) {
                i19 = i26 + 1;
            } else {
                if (i27 <= i17) {
                    return i26;
                }
                i18 = i26 - 1;
            }
        }
        return ~i19;
    }

    public Object clone() {
        try {
            b bVar = (b) super.clone();
            try {
                bVar.f304617d = (int[]) this.f304617d.clone();
                bVar.f304618e = (int[]) this.f304618e.clone();
                return bVar;
            } catch (CloneNotSupportedException unused) {
                return bVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public int d(int i16) {
        int iC = c(this.f304617d, this.f304619f, i16);
        if (iC < 0) {
            return 0;
        }
        return this.f304618e[iC];
    }

    public int e(int i16) {
        return c(this.f304617d, this.f304619f, i16);
    }

    public final int[] f(int[] iArr, int i16, int i17, int i18) {
        if (i16 > iArr.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + iArr.length + " currentSize: " + i16);
        }
        if (i16 + 1 <= iArr.length) {
            System.arraycopy(iArr, i17, iArr, i17 + 1, i16 - i17);
            iArr[i17] = i18;
            return iArr;
        }
        int[] iArr2 = new int[i16 <= 4 ? 8 : i16 + (i16 >> 1)];
        System.arraycopy(iArr, 0, iArr2, 0, i17);
        iArr2[i17] = i18;
        System.arraycopy(iArr, i17, iArr2, i17 + 1, iArr.length - i17);
        return iArr2;
    }

    public void g(int i16, int i17) {
        int iC = c(this.f304617d, this.f304619f, i16);
        if (iC >= 0) {
            this.f304618e[iC] = i17;
            return;
        }
        int i18 = ~iC;
        this.f304617d = f(this.f304617d, this.f304619f, i18, i16);
        this.f304618e = f(this.f304618e, this.f304619f, i18, i17);
        this.f304619f++;
    }

    public String toString() {
        int i16 = this.f304619f;
        if (i16 <= 0) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(i16 * 28);
        sb6.append('{');
        for (int i17 = 0; i17 < this.f304619f; i17++) {
            if (i17 > 0) {
                sb6.append(", ");
            }
            sb6.append(this.f304617d[i17]);
            sb6.append('=');
            sb6.append(this.f304618e[i17]);
        }
        sb6.append('}');
        return sb6.toString();
    }

    public b(int i16) {
        if (i16 == 0) {
            int[] iArr = f304616g;
            this.f304617d = iArr;
            this.f304618e = iArr;
        } else {
            int[] iArr2 = new int[i16];
            this.f304617d = iArr2;
            this.f304618e = new int[iArr2.length];
        }
        this.f304619f = 0;
    }
}
