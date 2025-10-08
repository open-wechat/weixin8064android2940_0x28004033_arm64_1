package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class u0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f300035d;

    /* renamed from: e, reason: collision with root package name */
    public Object f300036e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f300037f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f2 f300038g;

    /* renamed from: h, reason: collision with root package name */
    public int f300039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(f2 f2Var, Continuation continuation) {
        super(continuation);
        this.f300038g = f2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f300037f = obj;
        this.f300039h |= Integer.MIN_VALUE;
        return this.f300038g.w(null, this);
    }
}
