package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f358434d;

    /* renamed from: e, reason: collision with root package name */
    public Object f358435e;

    /* renamed from: f, reason: collision with root package name */
    public Object f358436f;

    /* renamed from: g, reason: collision with root package name */
    public Object f358437g;

    /* renamed from: h, reason: collision with root package name */
    public Object f358438h;

    /* renamed from: i, reason: collision with root package name */
    public Object f358439i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f358440m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f358441n;

    /* renamed from: o, reason: collision with root package name */
    public int f358442o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f358441n = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358440m = obj;
        this.f358442o |= Integer.MIN_VALUE;
        return this.f358441n.q(null, null, false, this);
    }
}
