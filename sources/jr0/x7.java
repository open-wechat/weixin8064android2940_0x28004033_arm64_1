package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283034d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283035e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f283036f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f283037g;

    /* renamed from: h, reason: collision with root package name */
    public int f283038h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f283037g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283036f = obj;
        this.f283038h |= Integer.MIN_VALUE;
        return this.f283037g.q0(false, this);
    }
}
