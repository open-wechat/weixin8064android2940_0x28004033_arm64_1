package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348399d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348400e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348401f;

    /* renamed from: g, reason: collision with root package name */
    public Object f348402g;

    /* renamed from: h, reason: collision with root package name */
    public Object f348403h;

    /* renamed from: i, reason: collision with root package name */
    public Object f348404i;

    /* renamed from: m, reason: collision with root package name */
    public Object f348405m;

    /* renamed from: n, reason: collision with root package name */
    public Object f348406n;

    /* renamed from: o, reason: collision with root package name */
    public Object f348407o;

    /* renamed from: p, reason: collision with root package name */
    public Object f348408p;

    /* renamed from: q, reason: collision with root package name */
    public Object f348409q;

    /* renamed from: r, reason: collision with root package name */
    public Object f348410r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f348411s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c5 f348412t;

    /* renamed from: u, reason: collision with root package name */
    public int f348413u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f348412t = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348411s = obj;
        this.f348413u |= Integer.MIN_VALUE;
        return c5.R3(this.f348412t, this);
    }
}
