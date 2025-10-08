package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14278d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14279e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14280f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14281g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14282h;

    /* renamed from: i, reason: collision with root package name */
    public long f14283i;

    /* renamed from: m, reason: collision with root package name */
    public long f14284m;

    /* renamed from: n, reason: collision with root package name */
    public long f14285n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14286o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ q f14287p;

    /* renamed from: q, reason: collision with root package name */
    public int f14288q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, Continuation continuation) {
        super(continuation);
        this.f14287p = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14286o = obj;
        this.f14288q |= Integer.MIN_VALUE;
        return this.f14287p.i(null, false, false, false, null, this);
    }
}
