package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f427364d;

    /* renamed from: e */
    public Object f427365e;

    /* renamed from: f */
    public Object f427366f;

    /* renamed from: g */
    public Object f427367g;

    /* renamed from: h */
    public Object f427368h;

    /* renamed from: i */
    public Object f427369i;

    /* renamed from: m */
    public /* synthetic */ Object f427370m;

    /* renamed from: n */
    public final /* synthetic */ b2 f427371n;

    /* renamed from: o */
    public int f427372o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f427371n = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427370m = obj;
        this.f427372o |= Integer.MIN_VALUE;
        return b2.J3(this.f427371n, this);
    }
}
