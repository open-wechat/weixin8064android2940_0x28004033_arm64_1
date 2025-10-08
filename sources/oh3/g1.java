package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g1 extends vh5.d {

    /* renamed from: d */
    public Object f319695d;

    /* renamed from: e */
    public Object f319696e;

    /* renamed from: f */
    public Object f319697f;

    /* renamed from: g */
    public /* synthetic */ Object f319698g;

    /* renamed from: h */
    public final /* synthetic */ h1 f319699h;

    /* renamed from: i */
    public int f319700i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, Continuation continuation) {
        super(continuation);
        this.f319699h = h1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319698g = obj;
        this.f319700i |= Integer.MIN_VALUE;
        return this.f319699h.O3(null, this);
    }
}
