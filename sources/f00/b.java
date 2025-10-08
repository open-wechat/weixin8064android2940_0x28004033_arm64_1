package f00;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f224747d;

    /* renamed from: e */
    public final /* synthetic */ c f224748e;

    /* renamed from: f */
    public int f224749f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f224748e = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f224747d = obj;
        this.f224749f |= Integer.MIN_VALUE;
        return this.f224748e.I3(null, this);
    }
}
