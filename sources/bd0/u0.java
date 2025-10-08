package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14434d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14435e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f14436f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f14437g;

    /* renamed from: h, reason: collision with root package name */
    public int f14438h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f14437g = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14436f = obj;
        this.f14438h |= Integer.MIN_VALUE;
        return this.f14437g.b(null, this);
    }
}
