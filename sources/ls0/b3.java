package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299455d;

    /* renamed from: e, reason: collision with root package name */
    public long f299456e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f299457f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g5 f299458g;

    /* renamed from: h, reason: collision with root package name */
    public int f299459h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299458g = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299457f = obj;
        this.f299459h |= Integer.MIN_VALUE;
        return this.f299458g.h(null, 0L, this);
    }
}
