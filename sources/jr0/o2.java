package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282783d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282784e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282785f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282786g;

    /* renamed from: h, reason: collision with root package name */
    public int f282787h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282786g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282785f = obj;
        this.f282787h |= Integer.MIN_VALUE;
        return z7.g(this.f282786g, this);
    }
}
