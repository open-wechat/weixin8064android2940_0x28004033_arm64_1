package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class z3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f371279d;

    /* renamed from: e, reason: collision with root package name */
    public int f371280e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f371281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c4 f371282g;

    /* renamed from: h, reason: collision with root package name */
    public int f371283h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(c4 c4Var, Continuation continuation) {
        super(continuation);
        this.f371282g = c4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f371281f = obj;
        this.f371283h |= Integer.MIN_VALUE;
        return this.f371282g.f(null, 0, null, null, this);
    }
}
