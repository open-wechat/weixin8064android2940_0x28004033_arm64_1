package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f370494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f370495e;

    /* renamed from: f, reason: collision with root package name */
    public int f370496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(k2 k2Var, Continuation continuation) {
        super(continuation);
        this.f370495e = k2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370494d = obj;
        this.f370496f |= Integer.MIN_VALUE;
        return k2.D3(this.f370495e, null, this);
    }
}
