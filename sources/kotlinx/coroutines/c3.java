package kotlinx.coroutines;

/* loaded from: classes12.dex */
public abstract class c3 {

    /* renamed from: a, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.l0 f292811a = new kotlinx.coroutines.internal.l0("COMPLETING_ALREADY");

    /* renamed from: b, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.l0 f292812b = new kotlinx.coroutines.internal.l0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.l0 f292813c = new kotlinx.coroutines.internal.l0("COMPLETING_RETRY");

    /* renamed from: d, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.l0 f292814d = new kotlinx.coroutines.internal.l0("TOO_LATE_TO_CANCEL");

    /* renamed from: e, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.l0 f292815e = new kotlinx.coroutines.internal.l0("SEALED");

    /* renamed from: f, reason: collision with root package name */
    public static final u1 f292816f = new u1(false);

    /* renamed from: g, reason: collision with root package name */
    public static final u1 f292817g = new u1(true);

    public static final Object a(Object obj) {
        j2 j2Var;
        k2 k2Var = obj instanceof k2 ? (k2) obj : null;
        return (k2Var == null || (j2Var = k2Var.f293196a) == null) ? obj : j2Var;
    }
}
