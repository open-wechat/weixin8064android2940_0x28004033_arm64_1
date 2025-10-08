package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14268d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14269e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14270f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f14271g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p1 f14272h;

    /* renamed from: i, reason: collision with root package name */
    public int f14273i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14272h = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14271g = obj;
        this.f14273i |= Integer.MIN_VALUE;
        return this.f14272h.f(null, null, this);
    }
}
