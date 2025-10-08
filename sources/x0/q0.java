package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q0 extends vh5.d {

    /* renamed from: d */
    public Object f418912d;

    /* renamed from: e */
    public Object f418913e;

    /* renamed from: f */
    public /* synthetic */ Object f418914f;

    /* renamed from: g */
    public final /* synthetic */ t0 f418915g;

    /* renamed from: h */
    public int f418916h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(t0 t0Var, Continuation continuation) {
        super(continuation);
        this.f418915g = t0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418914f = obj;
        this.f418916h |= Integer.MIN_VALUE;
        return this.f418915g.a(null, this);
    }
}
