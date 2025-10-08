package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f292918d;

    /* renamed from: e */
    public final /* synthetic */ h1 f292919e;

    /* renamed from: f */
    public int f292920f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, Continuation continuation) {
        super(continuation);
        this.f292919e = h1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292918d = obj;
        this.f292920f |= Integer.MIN_VALUE;
        return this.f292919e.emit(null, this);
    }
}
