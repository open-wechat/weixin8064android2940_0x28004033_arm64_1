package h62;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259242d;

    /* renamed from: e, reason: collision with root package name */
    public Object f259243e;

    /* renamed from: f, reason: collision with root package name */
    public Object f259244f;

    /* renamed from: g, reason: collision with root package name */
    public Object f259245g;

    /* renamed from: h, reason: collision with root package name */
    public Object f259246h;

    /* renamed from: i, reason: collision with root package name */
    public Object f259247i;

    /* renamed from: m, reason: collision with root package name */
    public Object f259248m;

    /* renamed from: n, reason: collision with root package name */
    public Object f259249n;

    /* renamed from: o, reason: collision with root package name */
    public Object f259250o;

    /* renamed from: p, reason: collision with root package name */
    public int f259251p;

    /* renamed from: q, reason: collision with root package name */
    public int f259252q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f259253r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g f259254s;

    /* renamed from: t, reason: collision with root package name */
    public int f259255t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f259254s = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259253r = obj;
        this.f259255t |= Integer.MIN_VALUE;
        return g.A3(this.f259254s, null, null, null, null, this);
    }
}
