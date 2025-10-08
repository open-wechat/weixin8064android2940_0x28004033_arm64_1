package di3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f211730d;

    /* renamed from: e */
    public final /* synthetic */ j f211731e;

    /* renamed from: f */
    public int f211732f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Continuation continuation) {
        super(continuation);
        this.f211731e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f211730d = obj;
        this.f211732f |= Integer.MIN_VALUE;
        return this.f211731e.b(0, 0, 0, null, false, null, null, this);
    }
}
