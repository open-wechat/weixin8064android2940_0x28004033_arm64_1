package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292902d;

    /* renamed from: e, reason: collision with root package name */
    public Object f292903e;

    /* renamed from: f, reason: collision with root package name */
    public Object f292904f;

    /* renamed from: g, reason: collision with root package name */
    public Object f292905g;

    /* renamed from: h, reason: collision with root package name */
    public Object f292906h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f292907i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g3 f292908m;

    /* renamed from: n, reason: collision with root package name */
    public int f292909n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(g3 g3Var, Continuation continuation) {
        super(continuation);
        this.f292908m = g3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292907i = obj;
        this.f292909n |= Integer.MIN_VALUE;
        return this.f292908m.a(null, this);
    }
}
