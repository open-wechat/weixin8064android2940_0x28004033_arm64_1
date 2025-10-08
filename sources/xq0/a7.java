package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a7 extends vh5.d {

    /* renamed from: d */
    public Object f426229d;

    /* renamed from: e */
    public int f426230e;

    /* renamed from: f */
    public /* synthetic */ Object f426231f;

    /* renamed from: g */
    public final /* synthetic */ b7 f426232g;

    /* renamed from: h */
    public int f426233h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(b7 b7Var, Continuation continuation) {
        super(continuation);
        this.f426232g = b7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426231f = obj;
        this.f426233h |= Integer.MIN_VALUE;
        return this.f426232g.emit(null, this);
    }
}
