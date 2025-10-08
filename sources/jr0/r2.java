package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282865d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282866e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282868g;

    /* renamed from: h, reason: collision with root package name */
    public int f282869h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282868g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282867f = obj;
        this.f282869h |= Integer.MIN_VALUE;
        return this.f282868g.M(null, this);
    }
}
