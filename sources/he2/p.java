package he2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f260871d;

    /* renamed from: e */
    public Object f260872e;

    /* renamed from: f */
    public Object f260873f;

    /* renamed from: g */
    public Object f260874g;

    /* renamed from: h */
    public boolean f260875h;

    /* renamed from: i */
    public /* synthetic */ Object f260876i;

    /* renamed from: m */
    public final /* synthetic */ b0 f260877m;

    /* renamed from: n */
    public int f260878n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b0 b0Var, Continuation continuation) {
        super(continuation);
        this.f260877m = b0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260876i = obj;
        this.f260878n |= Integer.MIN_VALUE;
        return this.f260877m.h(0L, null, null, null, this);
    }
}
