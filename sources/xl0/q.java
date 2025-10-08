package xl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f424636d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f424637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f424638f;

    /* renamed from: g, reason: collision with root package name */
    public int f424639g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, Continuation continuation) {
        super(continuation);
        this.f424638f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424637e = obj;
        this.f424639g |= Integer.MIN_VALUE;
        return this.f424638f.p(null, this);
    }
}
