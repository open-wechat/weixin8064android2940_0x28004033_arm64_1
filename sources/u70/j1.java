package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370501d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370502e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f370503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k2 f370504g;

    /* renamed from: h, reason: collision with root package name */
    public int f370505h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(k2 k2Var, Continuation continuation) {
        super(continuation);
        this.f370504g = k2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370503f = obj;
        this.f370505h |= Integer.MIN_VALUE;
        return this.f370504g.E3(null, null, this);
    }
}
