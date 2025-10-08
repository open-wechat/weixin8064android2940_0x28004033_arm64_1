package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283350d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283351e;

    /* renamed from: f, reason: collision with root package name */
    public long f283352f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f283353g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f283354h;

    /* renamed from: i, reason: collision with root package name */
    public int f283355i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283354h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283353g = obj;
        this.f283355i |= Integer.MIN_VALUE;
        return this.f283354h.e(this);
    }
}
