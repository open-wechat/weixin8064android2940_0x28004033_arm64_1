package h82;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f259842d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f259843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f259844f;

    /* renamed from: g, reason: collision with root package name */
    public int f259845g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(x xVar, Continuation continuation) {
        super(continuation);
        this.f259844f = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259843e = obj;
        this.f259845g |= Integer.MIN_VALUE;
        return this.f259844f.e(null, this);
    }
}
