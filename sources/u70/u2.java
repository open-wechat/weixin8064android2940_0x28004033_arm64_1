package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class u2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f370653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f370654e;

    /* renamed from: f, reason: collision with root package name */
    public int f370655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f370654e = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370653d = obj;
        this.f370655f |= Integer.MIN_VALUE;
        return this.f370654e.g(this);
    }
}
