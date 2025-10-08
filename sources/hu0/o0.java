package hu0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f265033d;

    /* renamed from: e, reason: collision with root package name */
    public Object f265034e;

    /* renamed from: f, reason: collision with root package name */
    public Object f265035f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f265036g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c1 f265037h;

    /* renamed from: i, reason: collision with root package name */
    public int f265038i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(c1 c1Var, Continuation continuation) {
        super(continuation);
        this.f265037h = c1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f265036g = obj;
        this.f265038i |= Integer.MIN_VALUE;
        return c1.I3(this.f265037h, null, this);
    }
}
