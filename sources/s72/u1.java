package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f353361d;

    /* renamed from: e, reason: collision with root package name */
    public Object f353362e;

    /* renamed from: f, reason: collision with root package name */
    public Object f353363f;

    /* renamed from: g, reason: collision with root package name */
    public Object f353364g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f353365h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f353366i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b2 f353367m;

    /* renamed from: n, reason: collision with root package name */
    public int f353368n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f353367m = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353366i = obj;
        this.f353368n |= Integer.MIN_VALUE;
        return this.f353367m.O3(false, null, null, null, null, null, 0, this);
    }
}
