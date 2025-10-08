package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a1 extends vh5.d {

    /* renamed from: d */
    public Object f427285d;

    /* renamed from: e */
    public /* synthetic */ Object f427286e;

    /* renamed from: f */
    public final /* synthetic */ b2 f427287f;

    /* renamed from: g */
    public int f427288g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f427287f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427286e = obj;
        this.f427288g |= Integer.MIN_VALUE;
        return b2.C3(this.f427287f, null, this);
    }
}
