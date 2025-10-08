package f74;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f226907d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226908e;

    /* renamed from: f, reason: collision with root package name */
    public Object f226909f;

    /* renamed from: g, reason: collision with root package name */
    public Object f226910g;

    /* renamed from: h, reason: collision with root package name */
    public Object f226911h;

    /* renamed from: i, reason: collision with root package name */
    public Object f226912i;

    /* renamed from: m, reason: collision with root package name */
    public Object f226913m;

    /* renamed from: n, reason: collision with root package name */
    public Object f226914n;

    /* renamed from: o, reason: collision with root package name */
    public Object f226915o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f226916p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f226917q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ u7 f226918r;

    /* renamed from: s, reason: collision with root package name */
    public int f226919s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(u7 u7Var, Continuation continuation) {
        super(continuation);
        this.f226918r = u7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f226917q = obj;
        this.f226919s |= Integer.MIN_VALUE;
        return this.f226918r.H(null, null, false, null, null, null, this);
    }
}
