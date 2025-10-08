package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370579d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370580e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f370581f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e1 f370582g;

    /* renamed from: h, reason: collision with root package name */
    public int f370583h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f370582g = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370581f = obj;
        this.f370583h |= Integer.MIN_VALUE;
        return this.f370582g.a(null, 0, this);
    }
}
