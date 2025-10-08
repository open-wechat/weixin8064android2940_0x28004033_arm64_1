package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278240d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278241e;

    /* renamed from: f, reason: collision with root package name */
    public Object f278242f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f278243g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o1 f278244h;

    /* renamed from: i, reason: collision with root package name */
    public int f278245i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(o1 o1Var, Continuation continuation) {
        super(continuation);
        this.f278244h = o1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278243g = obj;
        this.f278245i |= Integer.MIN_VALUE;
        return this.f278244h.c(null, this);
    }
}
