package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f371076d;

    /* renamed from: e, reason: collision with root package name */
    public int f371077e;

    /* renamed from: f, reason: collision with root package name */
    public int f371078f;

    /* renamed from: g, reason: collision with root package name */
    public int f371079g;

    /* renamed from: h, reason: collision with root package name */
    public int f371080h;

    /* renamed from: i, reason: collision with root package name */
    public int f371081i;

    /* renamed from: m, reason: collision with root package name */
    public int f371082m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f371083n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c4 f371084o;

    /* renamed from: p, reason: collision with root package name */
    public int f371085p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(c4 c4Var, Continuation continuation) {
        super(continuation);
        this.f371084o = c4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f371083n = obj;
        this.f371085p |= Integer.MIN_VALUE;
        return this.f371084o.d(0, 0, 0, 0, false, this);
    }
}
