package sl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class y extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f357190d;

    /* renamed from: e */
    public final /* synthetic */ f0 f357191e;

    /* renamed from: f */
    public int f357192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f357191e = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f357190d = obj;
        this.f357192f |= Integer.MIN_VALUE;
        return f0.q(this.f357191e, 0, this);
    }
}
