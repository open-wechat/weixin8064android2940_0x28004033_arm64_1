package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q2 extends vh5.d {

    /* renamed from: d */
    public Object f353248d;

    /* renamed from: e */
    public /* synthetic */ Object f353249e;

    /* renamed from: f */
    public final /* synthetic */ n3 f353250f;

    /* renamed from: g */
    public int f353251g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(n3 n3Var, Continuation continuation) {
        super(continuation);
        this.f353250f = n3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353249e = obj;
        this.f353251g |= Integer.MIN_VALUE;
        return this.f353250f.N3(this);
    }
}
