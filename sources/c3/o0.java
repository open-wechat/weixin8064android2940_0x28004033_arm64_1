package c3;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f19315d;

    /* renamed from: e, reason: collision with root package name */
    public Object f19316e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f19317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f19318g;

    /* renamed from: h, reason: collision with root package name */
    public int f19319h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var, Continuation continuation) {
        super(continuation);
        this.f19318g = p0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f19317f = obj;
        this.f19319h |= Integer.MIN_VALUE;
        return this.f19318g.b(this);
    }
}
