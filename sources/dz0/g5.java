package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class g5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f217181d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217182e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217183f;

    /* renamed from: g, reason: collision with root package name */
    public Object f217184g;

    /* renamed from: h, reason: collision with root package name */
    public Object f217185h;

    /* renamed from: i, reason: collision with root package name */
    public long f217186i;

    /* renamed from: m, reason: collision with root package name */
    public long f217187m;

    /* renamed from: n, reason: collision with root package name */
    public int f217188n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f217189o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w6 f217190p;

    /* renamed from: q, reason: collision with root package name */
    public int f217191q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(w6 w6Var, Continuation continuation) {
        super(continuation);
        this.f217190p = w6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217189o = obj;
        this.f217191q |= Integer.MIN_VALUE;
        return this.f217190p.mc(0L, null, 0, 0L, null, null, this);
    }
}
