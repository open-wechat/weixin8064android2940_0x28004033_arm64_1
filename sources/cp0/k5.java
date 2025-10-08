package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f204884d;

    /* renamed from: e, reason: collision with root package name */
    public Object f204885e;

    /* renamed from: f, reason: collision with root package name */
    public Object f204886f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f204887g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q6 f204888h;

    /* renamed from: i, reason: collision with root package name */
    public int f204889i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(q6 q6Var, Continuation continuation) {
        super(continuation);
        this.f204888h = q6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f204887g = obj;
        this.f204889i |= Integer.MIN_VALUE;
        return q6.f4(this.f204888h, null, null, this);
    }
}
