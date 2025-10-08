package cf4;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m0 extends vh5.d {

    /* renamed from: d */
    public Object f23451d;

    /* renamed from: e */
    public /* synthetic */ Object f23452e;

    /* renamed from: f */
    public final /* synthetic */ n0 f23453f;

    /* renamed from: g */
    public int f23454g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f23453f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f23452e = obj;
        this.f23454g |= Integer.MIN_VALUE;
        return this.f23453f.e(this);
    }
}
