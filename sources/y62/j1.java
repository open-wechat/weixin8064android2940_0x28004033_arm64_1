package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430950d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430951e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f430952f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f430953g;

    /* renamed from: h, reason: collision with root package name */
    public int f430954h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m1 m1Var, Continuation continuation) {
        super(continuation);
        this.f430953g = m1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430952f = obj;
        this.f430954h |= Integer.MIN_VALUE;
        return this.f430953g.Q3(null, 0, 0L, this);
    }
}
