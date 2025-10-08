package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430597d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430598e;

    /* renamed from: f, reason: collision with root package name */
    public Object f430599f;

    /* renamed from: g, reason: collision with root package name */
    public float f430600g;

    /* renamed from: h, reason: collision with root package name */
    public float f430601h;

    /* renamed from: i, reason: collision with root package name */
    public float f430602i;

    /* renamed from: m, reason: collision with root package name */
    public float f430603m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f430604n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k5 f430605o;

    /* renamed from: p, reason: collision with root package name */
    public int f430606p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(k5 k5Var, Continuation continuation) {
        super(continuation);
        this.f430605o = k5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430604n = obj;
        this.f430606p |= Integer.MIN_VALUE;
        return k5.P3(this.f430605o, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, this);
    }
}
