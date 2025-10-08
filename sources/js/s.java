package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283359d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283360e;

    /* renamed from: f, reason: collision with root package name */
    public long f283361f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f283362g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f283363h;

    /* renamed from: i, reason: collision with root package name */
    public int f283364i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283363h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283362g = obj;
        this.f283364i |= Integer.MIN_VALUE;
        return this.f283363h.E(this);
    }
}
