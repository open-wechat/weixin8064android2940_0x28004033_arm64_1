package a95;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class x0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f1965d;

    /* renamed from: e, reason: collision with root package name */
    public int f1966e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f1967f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1 f1968g;

    /* renamed from: h, reason: collision with root package name */
    public int f1969h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f1968g = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1967f = obj;
        this.f1969h |= Integer.MIN_VALUE;
        return this.f1968g.f(null, 0, null, null, this);
    }
}
