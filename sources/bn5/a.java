package bn5;

/* loaded from: classes6.dex */
public class a implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public char[] f17156d;

    /* renamed from: e, reason: collision with root package name */
    public int f17157e;

    public a() {
        this(32);
    }

    public a a(char c16) {
        d(this.f17157e + 1);
        char[] cArr = this.f17156d;
        int i16 = this.f17157e;
        this.f17157e = i16 + 1;
        cArr[i16] = c16;
        return this;
    }

    public a b(Object obj) {
        return obj == null ? this : c(obj.toString());
    }

    public a c(String str) {
        int length;
        if (str != null && (length = str.length()) > 0) {
            int i16 = this.f17157e;
            d(i16 + length);
            str.getChars(0, length, this.f17156d, i16);
            this.f17157e += length;
        }
        return this;
    }

    public Object clone() {
        a aVar = (a) super.clone();
        char[] cArr = new char[this.f17156d.length];
        aVar.f17156d = cArr;
        char[] cArr2 = this.f17156d;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        return aVar;
    }

    public a d(int i16) {
        char[] cArr = this.f17156d;
        if (i16 > cArr.length) {
            char[] cArr2 = new char[i16 * 2];
            this.f17156d = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.f17157e);
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this != aVar) {
            int i16 = this.f17157e;
            if (i16 != aVar.f17157e) {
                return false;
            }
            char[] cArr = this.f17156d;
            char[] cArr2 = aVar.f17156d;
            for (int i17 = i16 - 1; i17 >= 0; i17--) {
                if (cArr[i17] != cArr2[i17]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int hashCode() {
        char[] cArr = this.f17156d;
        int i16 = 0;
        for (int i17 = this.f17157e - 1; i17 >= 0; i17--) {
            i16 = (i16 * 31) + cArr[i17];
        }
        return i16;
    }

    public String toString() {
        return new String(this.f17156d, 0, this.f17157e);
    }

    public a(int i16) {
        this.f17156d = new char[i16 <= 0 ? 32 : i16];
    }
}
