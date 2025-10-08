package e45;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d0 extends vh5.d {

    /* renamed from: d */
    public Object f218513d;

    /* renamed from: e */
    public /* synthetic */ Object f218514e;

    /* renamed from: f */
    public final /* synthetic */ n0 f218515f;

    /* renamed from: g */
    public int f218516g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f218515f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f218514e = obj;
        this.f218516g |= Integer.MIN_VALUE;
        return this.f218515f.I3(null, this);
    }
}
