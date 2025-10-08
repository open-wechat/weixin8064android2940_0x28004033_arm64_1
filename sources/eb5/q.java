package eb5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f220324d;

    /* renamed from: e */
    public Object f220325e;

    /* renamed from: f */
    public Object f220326f;

    /* renamed from: g */
    public /* synthetic */ Object f220327g;

    /* renamed from: h */
    public final /* synthetic */ a1 f220328h;

    /* renamed from: i */
    public int f220329i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f220328h = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f220327g = obj;
        this.f220329i |= Integer.MIN_VALUE;
        return a1.a(this.f220328h, null, null, null, null, this);
    }
}
