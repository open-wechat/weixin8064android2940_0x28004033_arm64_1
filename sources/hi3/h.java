package hi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f261934d;

    /* renamed from: e */
    public /* synthetic */ Object f261935e;

    /* renamed from: f */
    public final /* synthetic */ k f261936f;

    /* renamed from: g */
    public int f261937g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, Continuation continuation) {
        super(continuation);
        this.f261936f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261935e = obj;
        this.f261937g |= Integer.MIN_VALUE;
        return this.f261936f.e(this);
    }
}
