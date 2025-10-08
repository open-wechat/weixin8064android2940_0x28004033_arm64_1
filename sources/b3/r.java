package b3;

/* loaded from: classes12.dex */
public final class r implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public static final r f11480e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f11481f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f11482g;

    /* renamed from: h, reason: collision with root package name */
    public static final r f11483h;

    /* renamed from: i, reason: collision with root package name */
    public static final r f11484i;

    /* renamed from: m, reason: collision with root package name */
    public static final r f11485m;

    /* renamed from: n, reason: collision with root package name */
    public static final r f11486n;

    /* renamed from: d, reason: collision with root package name */
    public final int f11487d;

    static {
        r rVar = new r(100);
        r rVar2 = new r(200);
        r rVar3 = new r(300);
        r rVar4 = new r(400);
        f11480e = rVar4;
        r rVar5 = new r(500);
        f11481f = rVar5;
        r rVar6 = new r(600);
        f11482g = rVar6;
        r rVar7 = new r(700);
        r rVar8 = new r(800);
        r rVar9 = new r(900);
        f11483h = rVar3;
        f11484i = rVar4;
        f11485m = rVar5;
        f11486n = rVar7;
        ph5.c0.i(rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9);
    }

    public r(int i16) {
        this.f11487d = i16;
        boolean z16 = false;
        if (1 <= i16 && i16 < 1001) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        throw new IllegalArgumentException(("Font weight can be in range [1, 1000]. Current value: " + i16).toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(r other) {
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f11487d, other.f11487d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return this.f11487d == ((r) obj).f11487d;
        }
        return false;
    }

    public int hashCode() {
        return this.f11487d;
    }

    public String toString() {
        return "FontWeight(weight=" + this.f11487d + ')';
    }
}
