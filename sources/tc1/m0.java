package tc1;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m0 extends vh5.d {

    /* renamed from: d */
    public Object f363530d;

    /* renamed from: e */
    public /* synthetic */ Object f363531e;

    /* renamed from: f */
    public final /* synthetic */ n0 f363532f;

    /* renamed from: g */
    public int f363533g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f363532f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363531e = obj;
        this.f363533g |= Integer.MIN_VALUE;
        return this.f363532f.a(null, this);
    }
}
