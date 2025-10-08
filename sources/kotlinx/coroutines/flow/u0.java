package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f293061d;

    /* renamed from: e, reason: collision with root package name */
    public Object f293062e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f293063f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f293064g;

    /* renamed from: h, reason: collision with root package name */
    public int f293065h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f293064g = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293063f = obj;
        this.f293065h |= Integer.MIN_VALUE;
        return this.f293064g.emit(null, this);
    }
}
