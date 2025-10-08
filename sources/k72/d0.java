package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class d0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286754d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286755e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f286756f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f286757g;

    /* renamed from: h, reason: collision with root package name */
    public int f286758h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286757g = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286756f = obj;
        this.f286758h |= Integer.MIN_VALUE;
        return this.f286757g.U3(null, null, null, this);
    }
}
