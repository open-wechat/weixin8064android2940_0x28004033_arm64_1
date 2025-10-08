package js0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i8 extends vh5.d {

    /* renamed from: d */
    public Object f283550d;

    /* renamed from: e */
    public long f283551e;

    /* renamed from: f */
    public /* synthetic */ Object f283552f;

    /* renamed from: g */
    public final /* synthetic */ k8 f283553g;

    /* renamed from: h */
    public int f283554h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(k8 k8Var, Continuation continuation) {
        super(continuation);
        this.f283553g = k8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283552f = obj;
        this.f283554h |= Integer.MIN_VALUE;
        return this.f283553g.aa(null, 0L, this);
    }
}
