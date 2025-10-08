package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14242d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14243e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14244f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f14245g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p1 f14246h;

    /* renamed from: i, reason: collision with root package name */
    public int f14247i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14246h = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14245g = obj;
        this.f14247i |= Integer.MIN_VALUE;
        return this.f14246h.d(null, null, null, null, null, this);
    }
}
