package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286846d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286847e;

    /* renamed from: f, reason: collision with root package name */
    public int f286848f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f286849g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r0 f286850h;

    /* renamed from: i, reason: collision with root package name */
    public int f286851i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286850h = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286849g = obj;
        this.f286851i |= Integer.MIN_VALUE;
        return this.f286850h.O3(0, null, false, this);
    }
}
