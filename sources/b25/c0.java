package b25;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f11360d;

    /* renamed from: e, reason: collision with root package name */
    public Object f11361e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11362f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f11363g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f11364h;

    /* renamed from: i, reason: collision with root package name */
    public int f11365i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f11364h = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f11363g = obj;
        this.f11365i |= Integer.MIN_VALUE;
        return this.f11364h.T3(null, null, null, this);
    }
}
