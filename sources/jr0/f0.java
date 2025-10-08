package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282562d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282563e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282565g;

    /* renamed from: h, reason: collision with root package name */
    public int f282566h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282565g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282564f = obj;
        this.f282566h |= Integer.MIN_VALUE;
        return z7.a(this.f282565g, null, null, this);
    }
}
