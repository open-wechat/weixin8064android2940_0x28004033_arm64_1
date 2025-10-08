package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f293089d;

    /* renamed from: e */
    public int f293090e;

    /* renamed from: f */
    public final /* synthetic */ y0 f293091f;

    /* renamed from: g */
    public Object f293092g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f293091f = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293089d = obj;
        this.f293090e |= Integer.MIN_VALUE;
        return this.f293091f.a(null, this);
    }
}
