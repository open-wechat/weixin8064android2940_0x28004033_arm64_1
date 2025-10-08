package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f217417d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217418e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217419f;

    /* renamed from: g, reason: collision with root package name */
    public Object f217420g;

    /* renamed from: h, reason: collision with root package name */
    public Object f217421h;

    /* renamed from: i, reason: collision with root package name */
    public Object f217422i;

    /* renamed from: m, reason: collision with root package name */
    public Object f217423m;

    /* renamed from: n, reason: collision with root package name */
    public long f217424n;

    /* renamed from: o, reason: collision with root package name */
    public long f217425o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f217426p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ w6 f217427q;

    /* renamed from: r, reason: collision with root package name */
    public int f217428r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(w6 w6Var, Continuation continuation) {
        super(continuation);
        this.f217427q = w6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217426p = obj;
        this.f217428r |= Integer.MIN_VALUE;
        return this.f217427q.hc(null, null, 0L, 0L, null, null, this);
    }
}
