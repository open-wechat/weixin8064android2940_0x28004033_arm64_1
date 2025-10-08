package h82;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259833d;

    /* renamed from: e, reason: collision with root package name */
    public Object f259834e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f259835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f259836g;

    /* renamed from: h, reason: collision with root package name */
    public int f259837h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(x xVar, Continuation continuation) {
        super(continuation);
        this.f259836g = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259835f = obj;
        this.f259837h |= Integer.MIN_VALUE;
        return this.f259836g.c(null, this);
    }
}
