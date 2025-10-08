package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282814d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282815e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282816f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282817g;

    /* renamed from: h, reason: collision with root package name */
    public int f282818h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282817g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282816f = obj;
        this.f282818h |= Integer.MIN_VALUE;
        return this.f282817g.y(this);
    }
}
