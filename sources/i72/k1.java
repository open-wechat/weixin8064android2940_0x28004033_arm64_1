package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f267805d;

    /* renamed from: e, reason: collision with root package name */
    public Object f267806e;

    /* renamed from: f, reason: collision with root package name */
    public Object f267807f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f267808g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u1 f267809h;

    /* renamed from: i, reason: collision with root package name */
    public int f267810i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(u1 u1Var, Continuation continuation) {
        super(continuation);
        this.f267809h = u1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f267808g = obj;
        this.f267810i |= Integer.MIN_VALUE;
        return u1.P3(this.f267809h, null, 0, false, null, this);
    }
}
