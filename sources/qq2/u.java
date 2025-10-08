package qq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f339086d;

    /* renamed from: e, reason: collision with root package name */
    public Object f339087e;

    /* renamed from: f, reason: collision with root package name */
    public Object f339088f;

    /* renamed from: g, reason: collision with root package name */
    public Object f339089g;

    /* renamed from: h, reason: collision with root package name */
    public Object f339090h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f339091i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h0 f339092m;

    /* renamed from: n, reason: collision with root package name */
    public int f339093n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f339092m = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f339091i = obj;
        this.f339093n |= Integer.MIN_VALUE;
        return h0.Fa(this.f339092m, null, null, null, null, this);
    }
}
