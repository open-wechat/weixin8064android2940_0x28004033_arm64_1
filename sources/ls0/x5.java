package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f300158d;

    /* renamed from: e, reason: collision with root package name */
    public Object f300159e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f300160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l7 f300161g;

    /* renamed from: h, reason: collision with root package name */
    public int f300162h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(l7 l7Var, Continuation continuation) {
        super(continuation);
        this.f300161g = l7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f300160f = obj;
        this.f300162h |= Integer.MIN_VALUE;
        return this.f300161g.h(null, this);
    }
}
