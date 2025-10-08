package os0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d0 extends vh5.d {

    /* renamed from: d */
    public Object f321827d;

    /* renamed from: e */
    public /* synthetic */ Object f321828e;

    /* renamed from: f */
    public final /* synthetic */ e0 f321829f;

    /* renamed from: g */
    public int f321830g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, Continuation continuation) {
        super(continuation);
        this.f321829f = e0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321828e = obj;
        this.f321830g |= Integer.MIN_VALUE;
        return this.f321829f.d(this);
    }
}
