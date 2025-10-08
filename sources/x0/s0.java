package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s0 extends vh5.d {

    /* renamed from: d */
    public Object f418939d;

    /* renamed from: e */
    public Object f418940e;

    /* renamed from: f */
    public Object f418941f;

    /* renamed from: g */
    public /* synthetic */ Object f418942g;

    /* renamed from: h */
    public final /* synthetic */ t0 f418943h;

    /* renamed from: i */
    public int f418944i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, Continuation continuation) {
        super(continuation);
        this.f418943h = t0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418942g = obj;
        this.f418944i |= Integer.MIN_VALUE;
        return this.f418943h.c(null, null, this);
    }
}
