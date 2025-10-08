package uz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f376978d;

    /* renamed from: e, reason: collision with root package name */
    public Object f376979e;

    /* renamed from: f, reason: collision with root package name */
    public Object f376980f;

    /* renamed from: g, reason: collision with root package name */
    public Object f376981g;

    /* renamed from: h, reason: collision with root package name */
    public Object f376982h;

    /* renamed from: i, reason: collision with root package name */
    public Object f376983i;

    /* renamed from: m, reason: collision with root package name */
    public Object f376984m;

    /* renamed from: n, reason: collision with root package name */
    public Object f376985n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f376986o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ n f376987p;

    /* renamed from: q, reason: collision with root package name */
    public int f376988q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, Continuation continuation) {
        super(continuation);
        this.f376987p = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f376986o = obj;
        this.f376988q |= Integer.MIN_VALUE;
        return this.f376987p.b(null, null, null, this);
    }
}
