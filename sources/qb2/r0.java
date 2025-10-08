package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334840d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334841e;

    /* renamed from: f, reason: collision with root package name */
    public Object f334842f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f334843g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e4 f334844h;

    /* renamed from: i, reason: collision with root package name */
    public int f334845i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334844h = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334843g = obj;
        this.f334845i |= Integer.MIN_VALUE;
        return this.f334844h.n(null, null, null, this);
    }
}
