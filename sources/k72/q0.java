package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286865d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286866e;

    /* renamed from: f, reason: collision with root package name */
    public Object f286867f;

    /* renamed from: g, reason: collision with root package name */
    public Object f286868g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f286869h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r0 f286870i;

    /* renamed from: m, reason: collision with root package name */
    public int f286871m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286870i = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286869h = obj;
        this.f286871m |= Integer.MIN_VALUE;
        return this.f286870i.e4(null, this);
    }
}
