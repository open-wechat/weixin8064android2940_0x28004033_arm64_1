package uk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f373844d;

    /* renamed from: e, reason: collision with root package name */
    public Object f373845e;

    /* renamed from: f, reason: collision with root package name */
    public Object f373846f;

    /* renamed from: g, reason: collision with root package name */
    public Object f373847g;

    /* renamed from: h, reason: collision with root package name */
    public Object f373848h;

    /* renamed from: i, reason: collision with root package name */
    public Object f373849i;

    /* renamed from: m, reason: collision with root package name */
    public Object f373850m;

    /* renamed from: n, reason: collision with root package name */
    public Object f373851n;

    /* renamed from: o, reason: collision with root package name */
    public Object f373852o;

    /* renamed from: p, reason: collision with root package name */
    public int f373853p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f373854q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ i3 f373855r;

    /* renamed from: s, reason: collision with root package name */
    public int f373856s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(i3 i3Var, Continuation continuation) {
        super(continuation);
        this.f373855r = i3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373854q = obj;
        this.f373856s |= Integer.MIN_VALUE;
        return this.f373855r.f(null, null, null, null, null, 0, null, this);
    }
}
