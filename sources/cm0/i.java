package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f25070d;

    /* renamed from: e */
    public long f25071e;

    /* renamed from: f */
    public /* synthetic */ Object f25072f;

    /* renamed from: g */
    public final /* synthetic */ p f25073g;

    /* renamed from: h */
    public int f25074h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, Continuation continuation) {
        super(continuation);
        this.f25073g = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25072f = obj;
        this.f25074h |= Integer.MIN_VALUE;
        return this.f25073g.m(null, this);
    }
}
