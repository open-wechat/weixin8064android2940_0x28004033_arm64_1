package uf4;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f372652d;

    /* renamed from: e, reason: collision with root package name */
    public Object f372653e;

    /* renamed from: f, reason: collision with root package name */
    public Object f372654f;

    /* renamed from: g, reason: collision with root package name */
    public Object f372655g;

    /* renamed from: h, reason: collision with root package name */
    public int f372656h;

    /* renamed from: i, reason: collision with root package name */
    public int f372657i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f372658m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p f372659n;

    /* renamed from: o, reason: collision with root package name */
    public int f372660o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(continuation);
        this.f372659n = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f372658m = obj;
        this.f372660o |= Integer.MIN_VALUE;
        return p.b(this.f372659n, this);
    }
}
