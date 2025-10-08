package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f292913d;

    /* renamed from: e */
    public int f292914e;

    /* renamed from: f */
    public final /* synthetic */ h0 f292915f;

    /* renamed from: g */
    public Object f292916g;

    /* renamed from: h */
    public Object f292917h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f292915f = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292913d = obj;
        this.f292914e |= Integer.MIN_VALUE;
        return this.f292915f.a(null, this);
    }
}
