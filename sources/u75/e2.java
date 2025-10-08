package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370923d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370924e;

    /* renamed from: f, reason: collision with root package name */
    public Object f370925f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f370926g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t2 f370927h;

    /* renamed from: i, reason: collision with root package name */
    public int f370928i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(t2 t2Var, Continuation continuation) {
        super(continuation);
        this.f370927h = t2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370926g = obj;
        this.f370928i |= Integer.MIN_VALUE;
        return t2.n(this.f370927h, this);
    }
}
