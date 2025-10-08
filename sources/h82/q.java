package h82;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259853d;

    /* renamed from: e, reason: collision with root package name */
    public Object f259854e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f259855f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f259856g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x f259857h;

    /* renamed from: i, reason: collision with root package name */
    public int f259858i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, Continuation continuation) {
        super(continuation);
        this.f259857h = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259856g = obj;
        this.f259858i |= Integer.MIN_VALUE;
        return this.f259857h.i(null, false, this);
    }
}
