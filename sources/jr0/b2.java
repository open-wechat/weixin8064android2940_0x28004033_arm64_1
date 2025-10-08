package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282452d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282453e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282454f;

    /* renamed from: g, reason: collision with root package name */
    public Object f282455g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f282456h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f282457i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z7 f282458m;

    /* renamed from: n, reason: collision with root package name */
    public int f282459n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282458m = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282457i = obj;
        this.f282459n |= Integer.MIN_VALUE;
        return z7.e(this.f282458m, null, null, this);
    }
}
