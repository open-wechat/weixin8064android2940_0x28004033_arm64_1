package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f292952d;

    /* renamed from: e */
    public int f292953e;

    /* renamed from: f */
    public final /* synthetic */ m0 f292954f;

    /* renamed from: g */
    public Object f292955g;

    /* renamed from: h */
    public Object f292956h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, Continuation continuation) {
        super(continuation);
        this.f292954f = m0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292952d = obj;
        this.f292953e |= Integer.MIN_VALUE;
        return this.f292954f.a(null, this);
    }
}
