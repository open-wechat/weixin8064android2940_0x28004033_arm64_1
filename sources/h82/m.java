package h82;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259846d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f259847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f259848f;

    /* renamed from: g, reason: collision with root package name */
    public int f259849g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(x xVar, Continuation continuation) {
        super(continuation);
        this.f259848f = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259847e = obj;
        this.f259849g |= Integer.MIN_VALUE;
        return this.f259848f.f(null, this);
    }
}
