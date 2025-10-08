package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334520d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334521e;

    /* renamed from: f, reason: collision with root package name */
    public Object f334522f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f334523g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e4 f334524h;

    /* renamed from: i, reason: collision with root package name */
    public int f334525i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334524h = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334523g = obj;
        this.f334525i |= Integer.MIN_VALUE;
        return this.f334524h.D(0, 0, this);
    }
}
