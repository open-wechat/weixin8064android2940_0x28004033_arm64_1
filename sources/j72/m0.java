package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278258d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278259e;

    /* renamed from: f, reason: collision with root package name */
    public Object f278260f;

    /* renamed from: g, reason: collision with root package name */
    public Object f278261g;

    /* renamed from: h, reason: collision with root package name */
    public Object f278262h;

    /* renamed from: i, reason: collision with root package name */
    public Object f278263i;

    /* renamed from: m, reason: collision with root package name */
    public Object f278264m;

    /* renamed from: n, reason: collision with root package name */
    public Object f278265n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f278266o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f278267p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f278268q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ v0 f278269r;

    /* renamed from: s, reason: collision with root package name */
    public int f278270s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f278269r = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278268q = obj;
        this.f278270s |= Integer.MIN_VALUE;
        return this.f278269r.i(null, false, false, this);
    }
}
