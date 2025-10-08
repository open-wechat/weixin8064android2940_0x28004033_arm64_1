package a95;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f1882d;

    /* renamed from: e, reason: collision with root package name */
    public int f1883e;

    /* renamed from: f, reason: collision with root package name */
    public int f1884f;

    /* renamed from: g, reason: collision with root package name */
    public int f1885g;

    /* renamed from: h, reason: collision with root package name */
    public int f1886h;

    /* renamed from: i, reason: collision with root package name */
    public int f1887i;

    /* renamed from: m, reason: collision with root package name */
    public int f1888m;

    /* renamed from: n, reason: collision with root package name */
    public int f1889n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1890o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ a1 f1891p;

    /* renamed from: q, reason: collision with root package name */
    public int f1892q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f1891p = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1890o = obj;
        this.f1892q |= Integer.MIN_VALUE;
        return this.f1891p.d(0, 0, 0, 0, false, this);
    }
}
