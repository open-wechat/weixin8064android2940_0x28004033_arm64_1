package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x0 extends vh5.d {

    /* renamed from: d */
    public Object f432109d;

    /* renamed from: e */
    public /* synthetic */ Object f432110e;

    /* renamed from: f */
    public final /* synthetic */ e1 f432111f;

    /* renamed from: g */
    public int f432112g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f432111f = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f432110e = obj;
        this.f432112g |= Integer.MIN_VALUE;
        return this.f432111f.P3(null, this);
    }
}
