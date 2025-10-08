package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430614d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430615e;

    /* renamed from: f, reason: collision with root package name */
    public Object f430616f;

    /* renamed from: g, reason: collision with root package name */
    public int f430617g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f430618h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k8 f430619i;

    /* renamed from: m, reason: collision with root package name */
    public int f430620m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(k8 k8Var, Continuation continuation) {
        super(continuation);
        this.f430619i = k8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430618h = obj;
        this.f430620m |= Integer.MIN_VALUE;
        return this.f430619i.S(null, this);
    }
}
