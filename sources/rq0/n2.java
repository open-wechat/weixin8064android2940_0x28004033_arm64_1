package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348158d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f348159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c5 f348160f;

    /* renamed from: g, reason: collision with root package name */
    public int f348161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f348160f = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348159e = obj;
        this.f348161g |= Integer.MIN_VALUE;
        return c5.V3(this.f348160f, null, this);
    }
}
