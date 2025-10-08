package cb1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class y2 extends vh5.d {

    /* renamed from: d */
    public Object f21717d;

    /* renamed from: e */
    public /* synthetic */ Object f21718e;

    /* renamed from: f */
    public final /* synthetic */ z2 f21719f;

    /* renamed from: g */
    public int f21720g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f21719f = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f21718e = obj;
        this.f21720g |= Integer.MIN_VALUE;
        return this.f21719f.a(null, this);
    }
}
