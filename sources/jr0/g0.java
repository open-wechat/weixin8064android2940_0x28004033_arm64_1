package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282585d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282586e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282587f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f282588g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z7 f282589h;

    /* renamed from: i, reason: collision with root package name */
    public int f282590i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282589h = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282588g = obj;
        this.f282590i |= Integer.MIN_VALUE;
        return z7.b(this.f282589h, null, false, this);
    }
}
