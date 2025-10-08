package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class u extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283371d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283372e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f283373f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f283374g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f283375h;

    /* renamed from: i, reason: collision with root package name */
    public int f283376i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283375h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283374g = obj;
        this.f283376i |= Integer.MIN_VALUE;
        return this.f283375h.F(null, null, null, false, this);
    }
}
