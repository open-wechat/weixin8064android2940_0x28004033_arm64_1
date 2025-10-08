package lt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f300318d;

    /* renamed from: e */
    public /* synthetic */ Object f300319e;

    /* renamed from: f */
    public final /* synthetic */ g0 f300320f;

    /* renamed from: g */
    public int f300321g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, Continuation continuation) {
        super(continuation);
        this.f300320f = g0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f300319e = obj;
        this.f300321g |= Integer.MIN_VALUE;
        return g0.A3(this.f300320f, this);
    }
}
