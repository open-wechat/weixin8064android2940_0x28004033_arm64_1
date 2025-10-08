package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f282541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282542e;

    /* renamed from: f, reason: collision with root package name */
    public int f282543f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282542e = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282541d = obj;
        this.f282543f |= Integer.MIN_VALUE;
        return this.f282542e.V(null, null, this);
    }
}
