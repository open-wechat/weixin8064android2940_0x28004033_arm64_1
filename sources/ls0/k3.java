package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299741d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299742e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f299743f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g5 f299744g;

    /* renamed from: h, reason: collision with root package name */
    public int f299745h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299744g = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299743f = obj;
        this.f299745h |= Integer.MIN_VALUE;
        return this.f299744g.k(null, null, this);
    }
}
