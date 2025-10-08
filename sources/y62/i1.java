package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430871d;

    /* renamed from: e, reason: collision with root package name */
    public int f430872e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f430873f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f430874g;

    /* renamed from: h, reason: collision with root package name */
    public int f430875h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m1 m1Var, Continuation continuation) {
        super(continuation);
        this.f430874g = m1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430873f = obj;
        this.f430875h |= Integer.MIN_VALUE;
        return this.f430874g.P3(null, 0, this);
    }
}
