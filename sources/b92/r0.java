package b92;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f13352d;

    /* renamed from: e, reason: collision with root package name */
    public Object f13353e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f13354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f13355g;

    /* renamed from: h, reason: collision with root package name */
    public int f13356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c1 c1Var, Continuation continuation) {
        super(continuation);
        this.f13355g = c1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f13354f = obj;
        this.f13356h |= Integer.MIN_VALUE;
        return c1.f(this.f13355g, null, this);
    }
}
