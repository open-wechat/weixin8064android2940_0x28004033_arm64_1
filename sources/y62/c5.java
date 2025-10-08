package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430348d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430349e;

    /* renamed from: f, reason: collision with root package name */
    public Object f430350f;

    /* renamed from: g, reason: collision with root package name */
    public Object f430351g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f430352h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k5 f430353i;

    /* renamed from: m, reason: collision with root package name */
    public int f430354m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(k5 k5Var, Continuation continuation) {
        super(continuation);
        this.f430353i = k5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430352h = obj;
        this.f430354m |= Integer.MIN_VALUE;
        return k5.O3(this.f430353i, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, this);
    }
}
