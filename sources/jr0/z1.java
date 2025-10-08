package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283067d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283068e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283069f;

    /* renamed from: g, reason: collision with root package name */
    public Object f283070g;

    /* renamed from: h, reason: collision with root package name */
    public Object f283071h;

    /* renamed from: i, reason: collision with root package name */
    public long f283072i;

    /* renamed from: m, reason: collision with root package name */
    public int f283073m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f283074n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f283075o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ z7 f283076p;

    /* renamed from: q, reason: collision with root package name */
    public int f283077q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f283076p = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283075o = obj;
        this.f283077q |= Integer.MIN_VALUE;
        return z7.d(this.f283076p, null, null, 0L, 0, 0L, null, 0, null, false, false, null, this);
    }
}
