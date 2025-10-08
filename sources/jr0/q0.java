package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282833d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282834e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282836g;

    /* renamed from: h, reason: collision with root package name */
    public int f282837h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282836g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282835f = obj;
        this.f282837h |= Integer.MIN_VALUE;
        return this.f282836g.x(this);
    }
}
