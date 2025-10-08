package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class q8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f299945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299946e;

    /* renamed from: f, reason: collision with root package name */
    public int f299947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(q9 q9Var, Continuation continuation) {
        super(continuation);
        this.f299946e = q9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299945d = obj;
        this.f299947f |= Integer.MIN_VALUE;
        return this.f299946e.n0(this);
    }
}
