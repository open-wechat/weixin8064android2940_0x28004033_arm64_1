package cf4;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i0 extends vh5.d {

    /* renamed from: d */
    public Object f23432d;

    /* renamed from: e */
    public Object f23433e;

    /* renamed from: f */
    public Object f23434f;

    /* renamed from: g */
    public Object f23435g;

    /* renamed from: h */
    public /* synthetic */ Object f23436h;

    /* renamed from: i */
    public final /* synthetic */ n0 f23437i;

    /* renamed from: m */
    public int f23438m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f23437i = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f23436h = obj;
        this.f23438m |= Integer.MIN_VALUE;
        return this.f23437i.d(null, this);
    }
}
