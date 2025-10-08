package hu0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f265178d;

    /* renamed from: e, reason: collision with root package name */
    public Object f265179e;

    /* renamed from: f, reason: collision with root package name */
    public Object f265180f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f265181g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c1 f265182h;

    /* renamed from: i, reason: collision with root package name */
    public int f265183i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var, Continuation continuation) {
        super(continuation);
        this.f265182h = c1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f265181g = obj;
        this.f265183i |= Integer.MIN_VALUE;
        return this.f265182h.O3(null, this);
    }
}
