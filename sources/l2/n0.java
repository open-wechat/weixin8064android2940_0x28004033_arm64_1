package l2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f295214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f295215e;

    /* renamed from: f, reason: collision with root package name */
    public int f295216f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var, Continuation continuation) {
        super(continuation);
        this.f295215e = o0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f295214d = obj;
        this.f295216f |= Integer.MIN_VALUE;
        return this.f295215e.h(0L, null, this);
    }
}
