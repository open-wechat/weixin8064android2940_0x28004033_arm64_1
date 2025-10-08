package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f358425d;

    /* renamed from: e, reason: collision with root package name */
    public Object f358426e;

    /* renamed from: f, reason: collision with root package name */
    public Object f358427f;

    /* renamed from: g, reason: collision with root package name */
    public Object f358428g;

    /* renamed from: h, reason: collision with root package name */
    public Object f358429h;

    /* renamed from: i, reason: collision with root package name */
    public Object f358430i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f358431m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f358432n;

    /* renamed from: o, reason: collision with root package name */
    public int f358433o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Continuation continuation) {
        super(continuation);
        this.f358432n = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358431m = obj;
        this.f358433o |= Integer.MIN_VALUE;
        return this.f358432n.p(null, null, 0, false, this);
    }
}
