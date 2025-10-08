package pk4;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f328025d;

    /* renamed from: e, reason: collision with root package name */
    public Object f328026e;

    /* renamed from: f, reason: collision with root package name */
    public Object f328027f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f328028g;

    /* renamed from: h, reason: collision with root package name */
    public int f328029h;

    /* renamed from: i, reason: collision with root package name */
    public int f328030i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f328031m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ d0 f328032n;

    /* renamed from: o, reason: collision with root package name */
    public int f328033o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f328032n = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f328031m = obj;
        this.f328033o |= Integer.MIN_VALUE;
        return d0.a(this.f328032n, null, false, this);
    }
}
