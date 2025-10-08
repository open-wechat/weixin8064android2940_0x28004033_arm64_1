package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283294d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283295e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283296f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f283297g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f283298h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a0 f283299i;

    /* renamed from: m, reason: collision with root package name */
    public int f283300m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283299i = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283298h = obj;
        this.f283300m |= Integer.MIN_VALUE;
        return a0.t(this.f283299i, null, null, false, 0L, null, this);
    }
}
