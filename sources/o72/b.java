package o72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f317067d;

    /* renamed from: e */
    public final /* synthetic */ c f317068e;

    /* renamed from: f */
    public int f317069f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f317068e = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f317067d = obj;
        this.f317069f |= Integer.MIN_VALUE;
        return c.N3(this.f317068e, this);
    }
}
