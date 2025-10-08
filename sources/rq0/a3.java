package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f347754d;

    /* renamed from: e, reason: collision with root package name */
    public Object f347755e;

    /* renamed from: f, reason: collision with root package name */
    public Object f347756f;

    /* renamed from: g, reason: collision with root package name */
    public Object f347757g;

    /* renamed from: h, reason: collision with root package name */
    public Object f347758h;

    /* renamed from: i, reason: collision with root package name */
    public Object f347759i;

    /* renamed from: m, reason: collision with root package name */
    public Object f347760m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f347761n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c5 f347762o;

    /* renamed from: p, reason: collision with root package name */
    public int f347763p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f347762o = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347761n = obj;
        this.f347763p |= Integer.MIN_VALUE;
        return c5.X3(this.f347762o, null, null, null, null, null, null, null, false, this);
    }
}
