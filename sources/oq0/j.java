package oq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f321386e;

    /* renamed from: f, reason: collision with root package name */
    public int f321387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, Continuation continuation) {
        super(continuation);
        this.f321386e = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321385d = obj;
        this.f321387f |= Integer.MIN_VALUE;
        return this.f321386e.c(null, false, this);
    }
}
