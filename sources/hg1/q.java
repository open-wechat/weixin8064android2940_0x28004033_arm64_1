package hg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f261412d;

    /* renamed from: e */
    public final /* synthetic */ z f261413e;

    /* renamed from: f */
    public int f261414f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar, Continuation continuation) {
        super(continuation);
        this.f261413e = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261412d = obj;
        this.f261414f |= Integer.MIN_VALUE;
        return this.f261413e.d(null, null, this);
    }
}
