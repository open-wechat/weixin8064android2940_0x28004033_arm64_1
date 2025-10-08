package h82;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259824d;

    /* renamed from: e, reason: collision with root package name */
    public Object f259825e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f259826f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f259827g;

    /* renamed from: h, reason: collision with root package name */
    public int f259828h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(x xVar, Continuation continuation) {
        super(continuation);
        this.f259827g = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259826f = obj;
        this.f259828h |= Integer.MIN_VALUE;
        return this.f259827g.b(null, null, this);
    }
}
