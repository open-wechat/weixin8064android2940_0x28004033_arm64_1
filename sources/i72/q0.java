package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f267895d;

    /* renamed from: e, reason: collision with root package name */
    public Object f267896e;

    /* renamed from: f, reason: collision with root package name */
    public Object f267897f;

    /* renamed from: g, reason: collision with root package name */
    public long f267898g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f267899h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r0 f267900i;

    /* renamed from: m, reason: collision with root package name */
    public int f267901m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f267900i = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f267899h = obj;
        this.f267901m |= Integer.MIN_VALUE;
        return r0.O3(this.f267900i, 0L, null, this);
    }
}
