package ki3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f290078d;

    /* renamed from: e, reason: collision with root package name */
    public Object f290079e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f290080f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r4 f290081g;

    /* renamed from: h, reason: collision with root package name */
    public int f290082h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(r4 r4Var, Continuation continuation) {
        super(continuation);
        this.f290081g = r4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f290080f = obj;
        this.f290082h |= Integer.MIN_VALUE;
        return this.f290081g.d(null, this);
    }
}
