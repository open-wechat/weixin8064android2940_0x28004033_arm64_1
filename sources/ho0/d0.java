package ho0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f263508d;

    /* renamed from: e, reason: collision with root package name */
    public Object f263509e;

    /* renamed from: f, reason: collision with root package name */
    public Object f263510f;

    /* renamed from: g, reason: collision with root package name */
    public Object f263511g;

    /* renamed from: h, reason: collision with root package name */
    public Object f263512h;

    /* renamed from: i, reason: collision with root package name */
    public long f263513i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f263514m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f263515n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o0 f263516o;

    /* renamed from: p, reason: collision with root package name */
    public int f263517p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(o0 o0Var, Continuation continuation) {
        super(continuation);
        this.f263516o = o0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f263515n = obj;
        this.f263517p |= Integer.MIN_VALUE;
        return o0.a(this.f263516o, null, this);
    }
}
