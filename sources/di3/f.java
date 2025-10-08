package di3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f211727d;

    /* renamed from: e */
    public final /* synthetic */ j f211728e;

    /* renamed from: f */
    public int f211729f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, Continuation continuation) {
        super(continuation);
        this.f211728e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f211727d = obj;
        this.f211729f |= Integer.MIN_VALUE;
        return this.f211728e.a(null, 0, 0L, null, null, this);
    }
}
