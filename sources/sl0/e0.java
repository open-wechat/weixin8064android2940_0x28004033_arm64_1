package sl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f357091d;

    /* renamed from: e */
    public Object f357092e;

    /* renamed from: f */
    public /* synthetic */ Object f357093f;

    /* renamed from: g */
    public final /* synthetic */ f0 f357094g;

    /* renamed from: h */
    public int f357095h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f357094g = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f357093f = obj;
        this.f357095h |= Integer.MIN_VALUE;
        return f0.r(this.f357094g, 0, 0, 0, null, false, this);
    }
}
