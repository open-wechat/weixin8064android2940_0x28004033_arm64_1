package ia0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o0 extends vh5.d {

    /* renamed from: d */
    public Object f268646d;

    /* renamed from: e */
    public /* synthetic */ Object f268647e;

    /* renamed from: f */
    public final /* synthetic */ r0 f268648f;

    /* renamed from: g */
    public int f268649g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f268648f = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f268647e = obj;
        this.f268649g |= Integer.MIN_VALUE;
        return this.f268648f.aa(null, null, this);
    }
}
