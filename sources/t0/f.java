package t0;

/* loaded from: classes12.dex */
public class f implements Cloneable {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f360048h = new Object();

    /* renamed from: d, reason: collision with root package name */
    public boolean f360049d = false;

    /* renamed from: e, reason: collision with root package name */
    public long[] f360050e;

    /* renamed from: f, reason: collision with root package name */
    public Object[] f360051f;

    /* renamed from: g, reason: collision with root package name */
    public int f360052g;

    public f() {
        int i16;
        int i17 = 4;
        while (true) {
            i16 = 80;
            if (i17 >= 32) {
                break;
            }
            int i18 = (1 << i17) - 12;
            if (80 <= i18) {
                i16 = i18;
                break;
            }
            i17++;
        }
        int i19 = i16 / 8;
        this.f360050e = new long[i19];
        this.f360051f = new Object[i19];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public f clone() {
        try {
            f fVar = (f) super.clone();
            fVar.f360050e = (long[]) this.f360050e.clone();
            fVar.f360051f = (Object[]) this.f360051f.clone();
            return fVar;
        } catch (CloneNotSupportedException e16) {
            throw new AssertionError(e16);
        }
    }

    public final void b() {
        int i16 = this.f360052g;
        long[] jArr = this.f360050e;
        Object[] objArr = this.f360051f;
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18++) {
            Object obj = objArr[i18];
            if (obj != f360048h) {
                if (i18 != i17) {
                    jArr[i17] = jArr[i18];
                    objArr[i17] = obj;
                    objArr[i18] = null;
                }
                i17++;
            }
        }
        this.f360049d = false;
        this.f360052g = i17;
    }

    public Object c(long j16, Object obj) {
        Object obj2;
        int iB = e.b(this.f360050e, this.f360052g, j16);
        return (iB < 0 || (obj2 = this.f360051f[iB]) == f360048h) ? obj : obj2;
    }

    public void clear() {
        int i16 = this.f360052g;
        Object[] objArr = this.f360051f;
        for (int i17 = 0; i17 < i16; i17++) {
            objArr[i17] = null;
        }
        this.f360052g = 0;
        this.f360049d = false;
    }

    public void d(long j16, Object obj) {
        int iB = e.b(this.f360050e, this.f360052g, j16);
        if (iB >= 0) {
            this.f360051f[iB] = obj;
            return;
        }
        int i16 = ~iB;
        int i17 = this.f360052g;
        if (i16 < i17) {
            Object[] objArr = this.f360051f;
            if (objArr[i16] == f360048h) {
                this.f360050e[i16] = j16;
                objArr[i16] = obj;
                return;
            }
        }
        if (this.f360049d && i17 >= this.f360050e.length) {
            b();
            i16 = ~e.b(this.f360050e, this.f360052g, j16);
        }
        int i18 = this.f360052g;
        if (i18 >= this.f360050e.length) {
            int i19 = (i18 + 1) * 8;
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
            int i28 = i19 / 8;
            long[] jArr = new long[i28];
            Object[] objArr2 = new Object[i28];
            long[] jArr2 = this.f360050e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f360051f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f360050e = jArr;
            this.f360051f = objArr2;
        }
        int i29 = this.f360052g - i16;
        if (i29 != 0) {
            long[] jArr3 = this.f360050e;
            int i36 = i16 + 1;
            System.arraycopy(jArr3, i16, jArr3, i36, i29);
            Object[] objArr4 = this.f360051f;
            System.arraycopy(objArr4, i16, objArr4, i36, this.f360052g - i16);
        }
        this.f360050e[i16] = j16;
        this.f360051f[i16] = obj;
        this.f360052g++;
    }

    public int e() {
        if (this.f360049d) {
            b();
        }
        return this.f360052g;
    }

    public Object f(int i16) {
        if (this.f360049d) {
            b();
        }
        return this.f360051f[i16];
    }

    public String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(this.f360052g * 28);
        sb6.append('{');
        for (int i16 = 0; i16 < this.f360052g; i16++) {
            if (i16 > 0) {
                sb6.append(", ");
            }
            if (this.f360049d) {
                b();
            }
            sb6.append(this.f360050e[i16]);
            sb6.append('=');
            Object objF = f(i16);
            if (objF != this) {
                sb6.append(objF);
            } else {
                sb6.append("(this Map)");
            }
        }
        sb6.append('}');
        return sb6.toString();
    }
}
