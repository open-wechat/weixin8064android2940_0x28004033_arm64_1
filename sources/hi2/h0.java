package hi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public long f261808d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f261809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f261810f;

    /* renamed from: g, reason: collision with root package name */
    public int f261811g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f261810f = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261809e = obj;
        this.f261811g |= Integer.MIN_VALUE;
        return a1.A3(this.f261810f, null, this);
    }
}
