package ne;

/* loaded from: classes8.dex */
public final class c2 implements Comparable {

    /* renamed from: e */
    public static final b2 f310530e = new b2(null);

    /* renamed from: f */
    public static final c2 f310531f = new c2(new int[]{0, 0, 0});

    /* renamed from: g */
    public static final c2 f310532g = new c2(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE});

    /* renamed from: d */
    public final int[] f310533d;

    public c2(int[] iArr) {
        this.f310533d = iArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        c2 other = (c2) obj;
        kotlin.jvm.internal.o.g(other, "other");
        for (int i16 = 0; i16 < 3; i16++) {
            int i17 = this.f310533d[i16];
            int i18 = other.f310533d[i16];
            if (i17 != i18) {
                return i17 - i18;
            }
        }
        return 0;
    }
}
