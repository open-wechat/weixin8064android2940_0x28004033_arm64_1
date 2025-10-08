package of5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f319372d;

    /* renamed from: e, reason: collision with root package name */
    public Object f319373e;

    /* renamed from: f, reason: collision with root package name */
    public Object f319374f;

    /* renamed from: g, reason: collision with root package name */
    public Object f319375g;

    /* renamed from: h, reason: collision with root package name */
    public Object f319376h;

    /* renamed from: i, reason: collision with root package name */
    public Object f319377i;

    /* renamed from: m, reason: collision with root package name */
    public Object f319378m;

    /* renamed from: n, reason: collision with root package name */
    public Object f319379n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f319380o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f319381p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ s f319382q;

    /* renamed from: r, reason: collision with root package name */
    public int f319383r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(s sVar, Continuation continuation) {
        super(continuation);
        this.f319382q = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319381p = obj;
        this.f319383r |= Integer.MIN_VALUE;
        return this.f319382q.c(null, false, null, null, null, false, null, null, null, this);
    }
}
