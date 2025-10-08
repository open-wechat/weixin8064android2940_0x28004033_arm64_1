package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370591d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370592e;

    /* renamed from: f, reason: collision with root package name */
    public Object f370593f;

    /* renamed from: g, reason: collision with root package name */
    public Object f370594g;

    /* renamed from: h, reason: collision with root package name */
    public Object f370595h;

    /* renamed from: i, reason: collision with root package name */
    public Object f370596i;

    /* renamed from: m, reason: collision with root package name */
    public Object f370597m;

    /* renamed from: n, reason: collision with root package name */
    public int f370598n;

    /* renamed from: o, reason: collision with root package name */
    public long f370599o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f370600p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ z2 f370601q;

    /* renamed from: r, reason: collision with root package name */
    public int f370602r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f370601q = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370600p = obj;
        this.f370602r |= Integer.MIN_VALUE;
        return this.f370601q.d(null, null, 0, this);
    }
}
