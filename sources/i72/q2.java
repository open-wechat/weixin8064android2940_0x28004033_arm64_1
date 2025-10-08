package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f267904d;

    /* renamed from: e, reason: collision with root package name */
    public Object f267905e;

    /* renamed from: f, reason: collision with root package name */
    public Object f267906f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f267907g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f267908h;

    /* renamed from: i, reason: collision with root package name */
    public int f267909i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f267908h = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f267907g = obj;
        this.f267909i |= Integer.MIN_VALUE;
        return this.f267908h.U3(0, null, false, null, this);
    }
}
