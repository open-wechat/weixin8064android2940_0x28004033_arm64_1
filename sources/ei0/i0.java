package ei0;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f221413d;

    /* renamed from: e, reason: collision with root package name */
    public Object f221414e;

    /* renamed from: f, reason: collision with root package name */
    public Object f221415f;

    /* renamed from: g, reason: collision with root package name */
    public Object f221416g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f221417h;

    /* renamed from: i, reason: collision with root package name */
    public int f221418i;

    /* renamed from: m, reason: collision with root package name */
    public int f221419m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f221420n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v0 f221421o;

    /* renamed from: p, reason: collision with root package name */
    public int f221422p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f221421o = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f221420n = obj;
        this.f221422p |= Integer.MIN_VALUE;
        return this.f221421o.z0(false, null, this);
    }
}
