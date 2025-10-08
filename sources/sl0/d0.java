package sl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d0 extends vh5.d {

    /* renamed from: d */
    public Object f357085d;

    /* renamed from: e */
    public long f357086e;

    /* renamed from: f */
    public /* synthetic */ Object f357087f;

    /* renamed from: g */
    public final /* synthetic */ f0 f357088g;

    /* renamed from: h */
    public int f357089h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f357088g = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f357087f = obj;
        this.f357089h |= Integer.MIN_VALUE;
        return f0.s(this.f357088g, 0, 0, 0, false, this);
    }
}
