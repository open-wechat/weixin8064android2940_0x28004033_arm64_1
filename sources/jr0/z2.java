package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f283078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283079e;

    /* renamed from: f, reason: collision with root package name */
    public int f283080f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f283079e = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283078d = obj;
        this.f283080f |= Integer.MIN_VALUE;
        return this.f283079e.R(this);
    }
}
