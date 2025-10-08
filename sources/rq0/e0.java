package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f347890d;

    /* renamed from: e */
    public /* synthetic */ Object f347891e;

    /* renamed from: f */
    public final /* synthetic */ g0 f347892f;

    /* renamed from: g */
    public int f347893g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, Continuation continuation) {
        super(continuation);
        this.f347892f = g0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347891e = obj;
        this.f347893g |= Integer.MIN_VALUE;
        return this.f347892f.f(false, this);
    }
}
