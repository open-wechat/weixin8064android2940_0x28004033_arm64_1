package ac1;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k0 extends vh5.d {

    /* renamed from: d */
    public Object f2329d;

    /* renamed from: e */
    public Object f2330e;

    /* renamed from: f */
    public /* synthetic */ Object f2331f;

    /* renamed from: g */
    public final /* synthetic */ n0 f2332g;

    /* renamed from: h */
    public int f2333h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f2332g = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f2331f = obj;
        this.f2333h |= Integer.MIN_VALUE;
        return n0.a(this.f2332g, null, null, this);
    }
}
