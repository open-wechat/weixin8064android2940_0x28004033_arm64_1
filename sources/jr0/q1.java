package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282838d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282839e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282840f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f282841g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z7 f282842h;

    /* renamed from: i, reason: collision with root package name */
    public int f282843i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282842h = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282841g = obj;
        this.f282843i |= Integer.MIN_VALUE;
        return this.f282842h.z(null, null, this);
    }
}
