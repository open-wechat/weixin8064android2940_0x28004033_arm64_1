package hi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f261769d;

    /* renamed from: e */
    public long f261770e;

    /* renamed from: f */
    public /* synthetic */ Object f261771f;

    /* renamed from: g */
    public final /* synthetic */ c f261772g;

    /* renamed from: h */
    public int f261773h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f261772g = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261771f = obj;
        this.f261773h |= Integer.MIN_VALUE;
        return c.g(this.f261772g, this);
    }
}
