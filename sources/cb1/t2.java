package cb1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class t2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f21674d;

    /* renamed from: e */
    public final /* synthetic */ v2 f21675e;

    /* renamed from: f */
    public int f21676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(v2 v2Var, Continuation continuation) {
        super(continuation);
        this.f21675e = v2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f21674d = obj;
        this.f21676f |= Integer.MIN_VALUE;
        return this.f21675e.b(this);
    }
}
