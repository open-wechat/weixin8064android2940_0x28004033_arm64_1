package qq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f339071d;

    /* renamed from: e, reason: collision with root package name */
    public Object f339072e;

    /* renamed from: f, reason: collision with root package name */
    public Object f339073f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f339074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f339075h;

    /* renamed from: i, reason: collision with root package name */
    public int f339076i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f339075h = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f339074g = obj;
        this.f339076i |= Integer.MIN_VALUE;
        return this.f339075h.Ia(null, null, null, null, this);
    }
}
