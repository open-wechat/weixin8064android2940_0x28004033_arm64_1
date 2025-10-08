package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public long f217391d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217392e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217393f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f217394g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w6 f217395h;

    /* renamed from: i, reason: collision with root package name */
    public int f217396i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(w6 w6Var, Continuation continuation) {
        super(continuation);
        this.f217395h = w6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217394g = obj;
        this.f217396i |= Integer.MIN_VALUE;
        return this.f217395h.hh(0L, null, 0, this);
    }
}
