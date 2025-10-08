package jr2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class n0 extends vh5.d {

    /* renamed from: d */
    public Object f283195d;

    /* renamed from: e */
    public /* synthetic */ Object f283196e;

    /* renamed from: f */
    public final /* synthetic */ r0 f283197f;

    /* renamed from: g */
    public int f283198g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f283197f = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283196e = obj;
        this.f283198g |= Integer.MIN_VALUE;
        return r0.T(this.f283197f, this);
    }
}
