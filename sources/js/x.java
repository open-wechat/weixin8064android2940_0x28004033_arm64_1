package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283383d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283384e;

    /* renamed from: f, reason: collision with root package name */
    public long f283385f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f283386g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f283387h;

    /* renamed from: i, reason: collision with root package name */
    public int f283388i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283387h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283386g = obj;
        this.f283388i |= Integer.MIN_VALUE;
        return this.f283387h.a(this);
    }
}
