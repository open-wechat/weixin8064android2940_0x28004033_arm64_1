package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i0 extends vh5.d {

    /* renamed from: d */
    public Object f356569d;

    /* renamed from: e */
    public /* synthetic */ Object f356570e;

    /* renamed from: f */
    public final /* synthetic */ n0 f356571f;

    /* renamed from: g */
    public int f356572g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356571f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356570e = obj;
        this.f356572g |= Integer.MIN_VALUE;
        return this.f356571f.k(null, this);
    }
}
