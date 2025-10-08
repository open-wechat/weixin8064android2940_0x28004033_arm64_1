package qi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s0 extends vh5.d {

    /* renamed from: d */
    public Object f337423d;

    /* renamed from: e */
    public Object f337424e;

    /* renamed from: f */
    public Object f337425f;

    /* renamed from: g */
    public int f337426g;

    /* renamed from: h */
    public /* synthetic */ Object f337427h;

    /* renamed from: i */
    public final /* synthetic */ u0 f337428i;

    /* renamed from: m */
    public int f337429m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var, Continuation continuation) {
        super(continuation);
        this.f337428i = u0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f337427h = obj;
        this.f337429m |= Integer.MIN_VALUE;
        return this.f337428i.D3(null, 0, 0L, null, null, null, this);
    }
}
