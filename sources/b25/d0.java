package b25;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f11375d;

    /* renamed from: e, reason: collision with root package name */
    public Object f11376e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11377f;

    /* renamed from: g, reason: collision with root package name */
    public Object f11378g;

    /* renamed from: h, reason: collision with root package name */
    public Object f11379h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f11380i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h0 f11381m;

    /* renamed from: n, reason: collision with root package name */
    public int f11382n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f11381m = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f11380i = obj;
        this.f11382n |= Integer.MIN_VALUE;
        return h0.P3(this.f11381m, null, null, null, this);
    }
}
