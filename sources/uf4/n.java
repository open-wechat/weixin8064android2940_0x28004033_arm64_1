package uf4;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f372662d;

    /* renamed from: e, reason: collision with root package name */
    public Object f372663e;

    /* renamed from: f, reason: collision with root package name */
    public Object f372664f;

    /* renamed from: g, reason: collision with root package name */
    public Object f372665g;

    /* renamed from: h, reason: collision with root package name */
    public int f372666h;

    /* renamed from: i, reason: collision with root package name */
    public int f372667i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f372668m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p f372669n;

    /* renamed from: o, reason: collision with root package name */
    public int f372670o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(continuation);
        this.f372669n = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f372668m = obj;
        this.f372670o |= Integer.MIN_VALUE;
        return p.c(this.f372669n, this);
    }
}
