package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282822d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282823e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282824f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f282825g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z7 f282826h;

    /* renamed from: i, reason: collision with root package name */
    public int f282827i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282826h = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282825g = obj;
        this.f282827i |= Integer.MIN_VALUE;
        return z7.k(this.f282826h, null, this);
    }
}
