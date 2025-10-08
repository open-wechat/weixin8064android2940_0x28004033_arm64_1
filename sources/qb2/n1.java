package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334649d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334650e;

    /* renamed from: f, reason: collision with root package name */
    public Object f334651f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f334652g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e4 f334653h;

    /* renamed from: i, reason: collision with root package name */
    public int f334654i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334653h = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334652g = obj;
        this.f334654i |= Integer.MIN_VALUE;
        return this.f334653h.E(0, 0, 0, this);
    }
}
