package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348369d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348370e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f348371f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c5 f348372g;

    /* renamed from: h, reason: collision with root package name */
    public int f348373h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f348372g = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348371f = obj;
        this.f348373h |= Integer.MIN_VALUE;
        return c5.Q3(this.f348372g, null, null, this);
    }
}
