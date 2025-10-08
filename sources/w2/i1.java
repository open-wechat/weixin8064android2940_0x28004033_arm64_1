package w2;

/* loaded from: classes12.dex */
public abstract class i1 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f388540a = i3.u.b(14);

    /* renamed from: b, reason: collision with root package name */
    public static final long f388541b = i3.u.b(0);

    /* renamed from: c, reason: collision with root package name */
    public static final long f388542c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f388543d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f388544e = 0;

    static {
        int i16 = a2.y.f778k;
        f388542c = a2.y.f776i;
        f388543d = a2.y.f769b;
    }

    public static final Object a(Object obj, Object obj2, float f16) {
        return ((double) f16) < 0.5d ? obj : obj2;
    }

    public static final long b(long j16, long j17, float f16) {
        if (i3.u.c(j16) || i3.u.c(j17)) {
            return ((i3.t) a(new i3.t(j16), new i3.t(j17), f16)).f266518a;
        }
        if (!((i3.u.c(j16) || i3.u.c(j17)) ? false : true)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (i3.v.a(i3.t.b(j16), i3.t.b(j17))) {
            return i3.u.d(1095216660480L & j16, j3.a.a(i3.t.c(j16), i3.t.c(j17), f16));
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) i3.v.b(i3.t.b(j16))) + " and " + ((Object) i3.v.b(i3.t.b(j17)))).toString());
    }
}
