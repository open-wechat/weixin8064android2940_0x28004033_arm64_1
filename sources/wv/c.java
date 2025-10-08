package wv;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f417551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f417552e;

    /* renamed from: f, reason: collision with root package name */
    public int f417553f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Continuation continuation) {
        super(continuation);
        this.f417552e = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f417551d = obj;
        this.f417553f |= Integer.MIN_VALUE;
        return this.f417552e.ga(null, this);
    }
}
