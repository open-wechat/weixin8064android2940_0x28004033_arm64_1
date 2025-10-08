package me5;

/* loaded from: classes14.dex */
public class a implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public int[] f304613d = new int[10];

    /* renamed from: e, reason: collision with root package name */
    public boolean[] f304614e = new boolean[10];

    /* renamed from: f, reason: collision with root package name */
    public int f304615f = 0;

    public boolean a(int i16) {
        int i17;
        int[] iArr = this.f304613d;
        int i18 = this.f304615f - 1;
        int i19 = 0;
        while (true) {
            if (i19 > i18) {
                i17 = ~i19;
                break;
            }
            i17 = (i19 + i18) >>> 1;
            int i26 = iArr[i17];
            if (i26 >= i16) {
                if (i26 <= i16) {
                    break;
                }
                i18 = i17 - 1;
            } else {
                i19 = i17 + 1;
            }
        }
        return i17 >= 0;
    }

    public void b(int i16, boolean z16) {
        int i17;
        int[] iArr = this.f304613d;
        int i18 = this.f304615f - 1;
        int i19 = 0;
        while (true) {
            if (i19 <= i18) {
                i17 = (i19 + i18) >>> 1;
                int i26 = iArr[i17];
                if (i26 >= i16) {
                    if (i26 <= i16) {
                        break;
                    } else {
                        i18 = i17 - 1;
                    }
                } else {
                    i19 = i17 + 1;
                }
            } else {
                i17 = ~i19;
                break;
            }
        }
        if (i17 >= 0) {
            this.f304614e[i17] = z16;
            return;
        }
        int i27 = ~i17;
        int[] iArr2 = this.f304613d;
        int i28 = this.f304615f;
        if (i28 > iArr2.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + iArr2.length + " currentSize: " + i28);
        }
        if (i28 + 1 <= iArr2.length) {
            System.arraycopy(iArr2, i27, iArr2, i27 + 1, i28 - i27);
            iArr2[i27] = i16;
        } else {
            int[] iArr3 = new int[i28 <= 4 ? 8 : i28 + (i28 >> 1)];
            System.arraycopy(iArr2, 0, iArr3, 0, i27);
            iArr3[i27] = i16;
            System.arraycopy(iArr2, i27, iArr3, i27 + 1, iArr2.length - i27);
            iArr2 = iArr3;
        }
        this.f304613d = iArr2;
        boolean[] zArr = this.f304614e;
        int i29 = this.f304615f;
        if (i29 > zArr.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + zArr.length + " currentSize: " + i29);
        }
        if (i29 + 1 <= zArr.length) {
            System.arraycopy(zArr, i27, zArr, i27 + 1, i29 - i27);
            zArr[i27] = z16;
        } else {
            boolean[] zArr2 = new boolean[i29 > 4 ? i29 + (i29 >> 1) : 8];
            System.arraycopy(zArr, 0, zArr2, 0, i27);
            zArr2[i27] = z16;
            System.arraycopy(zArr, i27, zArr2, i27 + 1, zArr.length - i27);
            zArr = zArr2;
        }
        this.f304614e = zArr;
        this.f304615f++;
    }

    public Object clone() {
        try {
            a aVar = (a) super.clone();
            try {
                aVar.f304613d = (int[]) this.f304613d.clone();
                aVar.f304614e = (boolean[]) this.f304614e.clone();
                return aVar;
            } catch (CloneNotSupportedException unused) {
                return aVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public String toString() {
        int i16 = this.f304615f;
        if (i16 <= 0) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(i16 * 28);
        sb6.append('{');
        for (int i17 = 0; i17 < this.f304615f; i17++) {
            if (i17 > 0) {
                sb6.append(", ");
            }
            sb6.append(this.f304613d[i17]);
            sb6.append('=');
            sb6.append(this.f304614e[i17]);
        }
        sb6.append('}');
        return sb6.toString();
    }
}
