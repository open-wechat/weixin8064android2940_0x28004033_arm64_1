package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370570d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370571e;

    /* renamed from: f, reason: collision with root package name */
    public Object f370572f;

    /* renamed from: g, reason: collision with root package name */
    public Object f370573g;

    /* renamed from: h, reason: collision with root package name */
    public Object f370574h;

    /* renamed from: i, reason: collision with root package name */
    public Object f370575i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f370576m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z2 f370577n;

    /* renamed from: o, reason: collision with root package name */
    public int f370578o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f370577n = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370576m = obj;
        this.f370578o |= Integer.MIN_VALUE;
        return this.f370577n.c(null, null, 0, this);
    }
}
