package js0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j8 extends vh5.d {

    /* renamed from: d */
    public Object f283571d;

    /* renamed from: e */
    public Object f283572e;

    /* renamed from: f */
    public long f283573f;

    /* renamed from: g */
    public /* synthetic */ Object f283574g;

    /* renamed from: h */
    public final /* synthetic */ k8 f283575h;

    /* renamed from: i */
    public int f283576i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(k8 k8Var, Continuation continuation) {
        super(continuation);
        this.f283575h = k8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283574g = obj;
        this.f283576i |= Integer.MIN_VALUE;
        return this.f283575h.da(null, 0L, null, this);
    }
}
