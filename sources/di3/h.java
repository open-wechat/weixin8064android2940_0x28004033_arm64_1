package di3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f211733d;

    /* renamed from: e */
    public final /* synthetic */ j f211734e;

    /* renamed from: f */
    public int f211735f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, Continuation continuation) {
        super(continuation);
        this.f211734e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f211733d = obj;
        this.f211735f |= Integer.MIN_VALUE;
        return this.f211734e.c(false, null, null, this);
    }
}
