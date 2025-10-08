package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f293111d;

    /* renamed from: e */
    public final /* synthetic */ a1 f293112e;

    /* renamed from: f */
    public int f293113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f293112e = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293111d = obj;
        this.f293113f |= Integer.MIN_VALUE;
        return this.f293112e.emit(null, this);
    }
}
