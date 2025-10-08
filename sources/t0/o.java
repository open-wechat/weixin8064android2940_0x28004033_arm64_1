package t0;

/* loaded from: classes12.dex */
public class o implements Cloneable {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f360075h = new Object();

    /* renamed from: d, reason: collision with root package name */
    public boolean f360076d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f360077e;

    /* renamed from: f, reason: collision with root package name */
    public Object[] f360078f;

    /* renamed from: g, reason: collision with root package name */
    public int f360079g;

    public o() {
        this(10);
    }

    public void a(int i16, Object obj) {
        int i17 = this.f360079g;
        if (i17 != 0 && i16 <= this.f360077e[i17 - 1]) {
            g(i16, obj);
            return;
        }
        if (this.f360076d && i17 >= this.f360077e.length) {
            d();
        }
        int i18 = this.f360079g;
        if (i18 >= this.f360077e.length) {
            int i19 = (i18 + 1) * 4;
            int i26 = 4;
            while (true) {
                if (i26 >= 32) {
                    break;
                }
                int i27 = (1 << i26) - 12;
                if (i19 <= i27) {
                    i19 = i27;
                    break;
                }
                i26++;
            }
            int i28 = i19 / 4;
            int[] iArr = new int[i28];
            Object[] objArr = new Object[i28];
            int[] iArr2 = this.f360077e;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f360078f;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f360077e = iArr;
            this.f360078f = objArr;
        }
        this.f360077e[i18] = i16;
        this.f360078f[i18] = obj;
        this.f360079g = i18 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o clone() {
        try {
            o oVar = (o) super.clone();
            oVar.f360077e = (int[]) this.f360077e.clone();
            oVar.f360078f = (Object[]) this.f360078f.clone();
            return oVar;
        } catch (CloneNotSupportedException e16) {
            throw new AssertionError(e16);
        }
    }

    public boolean c(int i16) {
        if (this.f360076d) {
            d();
        }
        return e.a(this.f360077e, this.f360079g, i16) >= 0;
    }

    public final void d() {
        int i16 = this.f360079g;
        int[] iArr = this.f360077e;
        Object[] objArr = this.f360078f;
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18++) {
            Object obj = objArr[i18];
            if (obj != f360075h) {
                if (i18 != i17) {
                    iArr[i17] = iArr[i18];
                    objArr[i17] = obj;
                    objArr[i18] = null;
                }
                i17++;
            }
        }
        this.f360076d = false;
        this.f360079g = i17;
    }

    public Object e(int i16, Object obj) {
        Object obj2;
        int iA = e.a(this.f360077e, this.f360079g, i16);
        return (iA < 0 || (obj2 = this.f360078f[iA]) == f360075h) ? obj : obj2;
    }

    public int f(int i16) {
        if (this.f360076d) {
            d();
        }
        return this.f360077e[i16];
    }

    public void g(int i16, Object obj) {
        int iA = e.a(this.f360077e, this.f360079g, i16);
        if (iA >= 0) {
            this.f360078f[iA] = obj;
            return;
        }
        int i17 = ~iA;
        int i18 = this.f360079g;
        if (i17 < i18) {
            Object[] objArr = this.f360078f;
            if (objArr[i17] == f360075h) {
                this.f360077e[i17] = i16;
                objArr[i17] = obj;
                return;
            }
        }
        if (this.f360076d && i18 >= this.f360077e.length) {
            d();
            i17 = ~e.a(this.f360077e, this.f360079g, i16);
        }
        int i19 = this.f360079g;
        if (i19 >= this.f360077e.length) {
            int i26 = (i19 + 1) * 4;
            int i27 = 4;
            while (true) {
                if (i27 >= 32) {
                    break;
                }
                int i28 = (1 << i27) - 12;
                if (i26 <= i28) {
                    i26 = i28;
                    break;
                }
                i27++;
            }
            int i29 = i26 / 4;
            int[] iArr = new int[i29];
            Object[] objArr2 = new Object[i29];
            int[] iArr2 = this.f360077e;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f360078f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f360077e = iArr;
            this.f360078f = objArr2;
        }
        int i36 = this.f360079g - i17;
        if (i36 != 0) {
            int[] iArr3 = this.f360077e;
            int i37 = i17 + 1;
            System.arraycopy(iArr3, i17, iArr3, i37, i36);
            Object[] objArr4 = this.f360078f;
            System.arraycopy(objArr4, i17, objArr4, i37, this.f360079g - i17);
        }
        this.f360077e[i17] = i16;
        this.f360078f[i17] = obj;
        this.f360079g++;
    }

    public int h() {
        if (this.f360076d) {
            d();
        }
        return this.f360079g;
    }

    public Object i(int i16) {
        if (this.f360076d) {
            d();
        }
        return this.f360078f[i16];
    }

    public String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(this.f360079g * 28);
        sb6.append('{');
        for (int i16 = 0; i16 < this.f360079g; i16++) {
            if (i16 > 0) {
                sb6.append(", ");
            }
            sb6.append(f(i16));
            sb6.append('=');
            Object objI = i(i16);
            if (objI != this) {
                sb6.append(objI);
            } else {
                sb6.append("(this Map)");
            }
        }
        sb6.append('}');
        return sb6.toString();
    }

    public o(int i16) {
        this.f360076d = false;
        if (i16 == 0) {
            this.f360077e = e.f360046a;
            this.f360078f = e.f360047b;
            return;
        }
        int i17 = i16 * 4;
        int i18 = 4;
        while (true) {
            if (i18 >= 32) {
                break;
            }
            int i19 = (1 << i18) - 12;
            if (i17 <= i19) {
                i17 = i19;
                break;
            }
            i18++;
        }
        int i26 = i17 / 4;
        this.f360077e = new int[i26];
        this.f360078f = new Object[i26];
    }
}
