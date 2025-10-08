package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i0 extends vh5.d {

    /* renamed from: d */
    public Object f426411d;

    /* renamed from: e */
    public /* synthetic */ Object f426412e;

    /* renamed from: f */
    public final /* synthetic */ e1 f426413f;

    /* renamed from: g */
    public int f426414g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f426413f = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426412e = obj;
        this.f426414g |= Integer.MIN_VALUE;
        return e1.b(this.f426413f, this);
    }
}
