package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f283315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f283316e;

    /* renamed from: f, reason: collision with root package name */
    public int f283317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283316e = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283315d = obj;
        this.f283317f |= Integer.MIN_VALUE;
        return a0.x(this.f283316e, null, null, false, null, 0L, null, this);
    }
}
