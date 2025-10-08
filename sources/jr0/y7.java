package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283059d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283060e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f283061f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f283062g;

    /* renamed from: h, reason: collision with root package name */
    public int f283063h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f283062g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283061f = obj;
        this.f283063h |= Integer.MIN_VALUE;
        return this.f283062g.r0(null, this);
    }
}
