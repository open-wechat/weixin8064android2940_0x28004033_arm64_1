package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f352765d;

    /* renamed from: e, reason: collision with root package name */
    public Object f352766e;

    /* renamed from: f, reason: collision with root package name */
    public Object f352767f;

    /* renamed from: g, reason: collision with root package name */
    public Object f352768g;

    /* renamed from: h, reason: collision with root package name */
    public Object f352769h;

    /* renamed from: i, reason: collision with root package name */
    public Object f352770i;

    /* renamed from: m, reason: collision with root package name */
    public Object f352771m;

    /* renamed from: n, reason: collision with root package name */
    public Object f352772n;

    /* renamed from: o, reason: collision with root package name */
    public Object f352773o;

    /* renamed from: p, reason: collision with root package name */
    public Object f352774p;

    /* renamed from: q, reason: collision with root package name */
    public long f352775q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f352776r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ b2 f352777s;

    /* renamed from: t, reason: collision with root package name */
    public int f352778t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f352777s = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f352776r = obj;
        this.f352778t |= Integer.MIN_VALUE;
        return b2.M3(this.f352777s, null, null, null, null, null, null, null, this);
    }
}
