package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f347866d;

    /* renamed from: e, reason: collision with root package name */
    public Object f347867e;

    /* renamed from: f, reason: collision with root package name */
    public Object f347868f;

    /* renamed from: g, reason: collision with root package name */
    public Object f347869g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f347870h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c5 f347871i;

    /* renamed from: m, reason: collision with root package name */
    public int f347872m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f347871i = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347870h = obj;
        this.f347872m |= Integer.MIN_VALUE;
        return c5.Y3(this.f347871i, this);
    }
}
