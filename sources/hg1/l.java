package hg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f261388d;

    /* renamed from: e */
    public final /* synthetic */ z f261389e;

    /* renamed from: f */
    public int f261390f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z zVar, Continuation continuation) {
        super(continuation);
        this.f261389e = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261388d = obj;
        this.f261390f |= Integer.MIN_VALUE;
        return this.f261389e.c(null, null, this);
    }
}
