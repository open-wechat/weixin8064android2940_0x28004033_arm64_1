package wb;

/* loaded from: classes11.dex */
public abstract class s extends b implements u {

    /* renamed from: n, reason: collision with root package name */
    public static final Object f390303n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public static final r f390304o = new r();

    /* renamed from: i, reason: collision with root package name */
    public transient Object[] f390305i;

    /* renamed from: m, reason: collision with root package name */
    public final u f390306m = this;

    public boolean contains(Object obj) {
        return s(obj) >= 0;
    }

    public boolean containsKey(Object obj) {
        return contains(obj);
    }

    @Override // wb.b
    public int d() {
        return this.f390305i.length;
    }

    @Override // wb.b
    public void l(int i16) {
        this.f390305i[i16] = f390303n;
        this.f390277d--;
        this.f390279f++;
        e();
    }

    @Override // wb.b
    public int m(int i16) {
        int iA = a.a(i16);
        g(iA);
        this.f390305i = new Object[iA];
        return iA;
    }

    @Override // wb.b
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public s clone() {
        s sVar = (s) super.clone();
        sVar.f390305i = (Object[]) this.f390305i.clone();
        return sVar;
    }

    public final int p(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final boolean r(Object obj, Object obj2) {
        return obj != null ? obj.equals(obj2) : obj2 == null;
    }

    public int s(Object obj) {
        Object obj2;
        Object[] objArr = this.f390305i;
        int length = objArr.length;
        u uVar = this.f390306m;
        int iP = ((s) uVar).p(obj) & Integer.MAX_VALUE;
        int i16 = iP % length;
        Object obj3 = objArr[i16];
        if (obj3 != null && (obj3 == (obj2 = f390303n) || !((s) uVar).r(obj3, obj))) {
            int i17 = (iP % (length - 2)) + 1;
            while (true) {
                i16 -= i17;
                if (i16 < 0) {
                    i16 += length;
                }
                obj3 = objArr[i16];
                if (obj3 == null || (obj3 != obj2 && ((s) uVar).r(obj3, obj))) {
                    break;
                }
            }
        }
        if (obj3 == null) {
            return -1;
        }
        return i16;
    }

    public int w(Object obj) {
        Object obj2;
        Object[] objArr = this.f390305i;
        int length = objArr.length;
        u uVar = this.f390306m;
        int iP = ((s) uVar).p(obj) & Integer.MAX_VALUE;
        int i16 = iP % length;
        Object obj3 = objArr[i16];
        if (obj3 == null) {
            return i16;
        }
        Object obj4 = f390303n;
        if (obj3 == obj4 || !((s) uVar).r(obj3, obj)) {
            int i17 = (iP % (length - 2)) + 1;
            int i18 = obj3 == obj4 ? i16 : -1;
            do {
                i16 -= i17;
                if (i16 < 0) {
                    i16 += length;
                }
                obj2 = objArr[i16];
                if (i18 == -1 && obj2 == obj4) {
                    i18 = i16;
                }
                if (obj2 == null || obj2 == obj4) {
                    break;
                }
            } while (!((s) uVar).r(obj2, obj));
            if (obj2 == obj4) {
                while (obj2 != null && (obj2 == obj4 || !((s) uVar).r(obj2, obj))) {
                    i16 -= i17;
                    if (i16 < 0) {
                        i16 += length;
                    }
                    obj2 = objArr[i16];
                }
            }
            if (obj2 == null || obj2 == obj4) {
                return i18 == -1 ? i16 : i18;
            }
        }
        return (-i16) - 1;
    }

    public final void x(Object obj, Object obj2) {
        String str;
        StringBuilder sb6 = new StringBuilder("Equal objects must have equal hashcodes. During rehashing, Trove discovered that the following two objects claim to be equal (as in java.lang.Object.equals() or TObjectHashingStrategy.equals()) but their hashCodes (or those calculated by your TObjectHashingStrategy) are not equal.This violates the general contract of java.lang.Object.hashCode().  See bullet point two in that method's documentation. object #1 =");
        sb6.append(obj);
        String str2 = "";
        if (obj == null) {
            str = "";
        } else {
            str = " (" + obj.getClass() + ")";
        }
        sb6.append(str);
        sb6.append(", hashCode=");
        u uVar = this.f390306m;
        sb6.append(((s) uVar).p(obj));
        sb6.append("; object #2 =");
        sb6.append(obj2);
        if (obj2 != null) {
            str2 = " (" + obj2.getClass() + ")";
        }
        sb6.append(str2);
        sb6.append(", hashCode=");
        sb6.append(((s) uVar).p(obj2));
        throw new IllegalArgumentException(sb6.toString());
    }
}
