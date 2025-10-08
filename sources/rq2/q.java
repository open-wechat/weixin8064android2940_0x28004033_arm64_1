package rq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348602d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348603e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348604f;

    /* renamed from: g, reason: collision with root package name */
    public Object f348605g;

    /* renamed from: h, reason: collision with root package name */
    public Object f348606h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f348607i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f348608m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f348609n;

    /* renamed from: o, reason: collision with root package name */
    public int f348610o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, Continuation continuation) {
        super(continuation);
        this.f348609n = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348608m = obj;
        this.f348610o |= Integer.MIN_VALUE;
        return this.f348609n.a(null, null, null, false, null, this);
    }
}
