package tl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class g0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f365512d;

    /* renamed from: e, reason: collision with root package name */
    public Object f365513e;

    /* renamed from: f, reason: collision with root package name */
    public Object f365514f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f365515g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f365516h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f365517i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i0 f365518m;

    /* renamed from: n, reason: collision with root package name */
    public int f365519n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, Continuation continuation) {
        super(continuation);
        this.f365518m = i0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f365517i = obj;
        this.f365519n |= Integer.MIN_VALUE;
        return this.f365518m.a(null, null, false, this);
    }
}
