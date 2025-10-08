package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14294d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14295e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14296f;

    /* renamed from: g, reason: collision with root package name */
    public Object f14297g;

    /* renamed from: h, reason: collision with root package name */
    public Object f14298h;

    /* renamed from: i, reason: collision with root package name */
    public long f14299i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f14300m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p1 f14301n;

    /* renamed from: o, reason: collision with root package name */
    public int f14302o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14301n = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14300m = obj;
        this.f14302o |= Integer.MIN_VALUE;
        return this.f14301n.g(this);
    }
}
