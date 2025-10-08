package ie2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l0 extends vh5.d {

    /* renamed from: d */
    public Object f269546d;

    /* renamed from: e */
    public /* synthetic */ Object f269547e;

    /* renamed from: f */
    public final /* synthetic */ q0 f269548f;

    /* renamed from: g */
    public int f269549g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(q0 q0Var, Continuation continuation) {
        super(continuation);
        this.f269548f = q0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f269547e = obj;
        this.f269549g |= Integer.MIN_VALUE;
        return q0.e(this.f269548f, null, 0L, null, null, this);
    }
}
