package sr2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f358363d;

    /* renamed from: e, reason: collision with root package name */
    public Object f358364e;

    /* renamed from: f, reason: collision with root package name */
    public Object f358365f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f358366g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b0 f358367h;

    /* renamed from: i, reason: collision with root package name */
    public int f358368i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b0 b0Var, Continuation continuation) {
        super(continuation);
        this.f358367h = b0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358366g = obj;
        this.f358368i |= Integer.MIN_VALUE;
        return b0.b(this.f358367h, null, false, this);
    }
}
