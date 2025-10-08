package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f319827d;

    /* renamed from: e, reason: collision with root package name */
    public Object f319828e;

    /* renamed from: f, reason: collision with root package name */
    public Object f319829f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f319830g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f319831h;

    /* renamed from: i, reason: collision with root package name */
    public int f319832i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f319831h = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319830g = obj;
        this.f319832i |= Integer.MIN_VALUE;
        return this.f319831h.L3(null, null, this);
    }
}
