package ls0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class g0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299603d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299604e;

    /* renamed from: f, reason: collision with root package name */
    public Object f299605f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f299606g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f2 f299607h;

    /* renamed from: i, reason: collision with root package name */
    public int f299608i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(f2 f2Var, Continuation continuation) {
        super(continuation);
        this.f299607h = f2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299606g = obj;
        this.f299608i |= Integer.MIN_VALUE;
        Object objQ0 = this.f299607h.q0(null, null, this);
        return objQ0 == uh5.a.f373049d ? objQ0 : Result.m310boximpl(objQ0);
    }
}
