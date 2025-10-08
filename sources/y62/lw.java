package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class lw extends vh5.d {

    /* renamed from: d */
    public Object f431215d;

    /* renamed from: e */
    public /* synthetic */ Object f431216e;

    /* renamed from: f */
    public final /* synthetic */ nw f431217f;

    /* renamed from: g */
    public int f431218g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw(nw nwVar, Continuation continuation) {
        super(continuation);
        this.f431217f = nwVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431216e = obj;
        this.f431218g |= Integer.MIN_VALUE;
        return this.f431217f.l(this);
    }
}
