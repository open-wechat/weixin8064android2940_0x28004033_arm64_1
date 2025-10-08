package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348535d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348536e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f348537f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c5 f348538g;

    /* renamed from: h, reason: collision with root package name */
    public int f348539h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f348538g = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348537f = obj;
        this.f348539h |= Integer.MIN_VALUE;
        return c5.W3(this.f348538g, null, null, this);
    }
}
