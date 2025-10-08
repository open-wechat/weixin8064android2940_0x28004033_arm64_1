package os0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b0 extends vh5.d {

    /* renamed from: d */
    public Object f321799d;

    /* renamed from: e */
    public int f321800e;

    /* renamed from: f */
    public int f321801f;

    /* renamed from: g */
    public /* synthetic */ Object f321802g;

    /* renamed from: h */
    public final /* synthetic */ e0 f321803h;

    /* renamed from: i */
    public int f321804i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var, Continuation continuation) {
        super(continuation);
        this.f321803h = e0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321802g = obj;
        this.f321804i |= Integer.MIN_VALUE;
        return this.f321803h.c(0, 0, this);
    }
}
