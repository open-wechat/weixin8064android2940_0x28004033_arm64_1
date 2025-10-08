package h82;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259838d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f259839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f259840f;

    /* renamed from: g, reason: collision with root package name */
    public int f259841g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(x xVar, Continuation continuation) {
        super(continuation);
        this.f259840f = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259839e = obj;
        this.f259841g |= Integer.MIN_VALUE;
        return this.f259840f.d(null, this);
    }
}
