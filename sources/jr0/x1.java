package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283011d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283012e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f283013f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f283014g;

    /* renamed from: h, reason: collision with root package name */
    public int f283015h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f283014g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283013f = obj;
        this.f283015h |= Integer.MIN_VALUE;
        return this.f283014g.C(null, null, this);
    }
}
