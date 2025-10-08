package hf2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f261128d;

    /* renamed from: e, reason: collision with root package name */
    public Object f261129e;

    /* renamed from: f, reason: collision with root package name */
    public Object f261130f;

    /* renamed from: g, reason: collision with root package name */
    public Object f261131g;

    /* renamed from: h, reason: collision with root package name */
    public Object f261132h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f261133i;

    /* renamed from: m, reason: collision with root package name */
    public int f261134m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f261135n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ y0 f261136o;

    /* renamed from: p, reason: collision with root package name */
    public int f261137p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f261136o = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261135n = obj;
        this.f261137p |= Integer.MIN_VALUE;
        return this.f261136o.D3(null, null, 0, null, false, 0, this);
    }
}
