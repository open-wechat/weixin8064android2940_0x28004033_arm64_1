package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g2 extends vh5.d {

    /* renamed from: d */
    public Object f418733d;

    /* renamed from: e */
    public /* synthetic */ Object f418734e;

    /* renamed from: f */
    public final /* synthetic */ h2 f418735f;

    /* renamed from: g */
    public int f418736g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var, Continuation continuation) {
        super(continuation);
        this.f418735f = h2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418734e = obj;
        this.f418736g |= Integer.MIN_VALUE;
        return this.f418735f.b(this);
    }
}
