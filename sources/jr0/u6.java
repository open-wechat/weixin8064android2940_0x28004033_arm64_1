package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282936d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f282937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282938f;

    /* renamed from: g, reason: collision with root package name */
    public int f282939g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282938f = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282937e = obj;
        this.f282939g |= Integer.MIN_VALUE;
        return this.f282938f.n0(null, this);
    }
}
