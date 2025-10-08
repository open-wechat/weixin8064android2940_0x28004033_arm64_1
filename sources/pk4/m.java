package pk4;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f328034d;

    /* renamed from: e, reason: collision with root package name */
    public Object f328035e;

    /* renamed from: f, reason: collision with root package name */
    public Object f328036f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f328037g;

    /* renamed from: h, reason: collision with root package name */
    public int f328038h;

    /* renamed from: i, reason: collision with root package name */
    public int f328039i;

    /* renamed from: m, reason: collision with root package name */
    public int f328040m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f328041n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d0 f328042o;

    /* renamed from: p, reason: collision with root package name */
    public int f328043p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f328042o = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f328041n = obj;
        this.f328043p |= Integer.MIN_VALUE;
        return d0.b(this.f328042o, null, false, this);
    }
}
