package oq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f321368e;

    /* renamed from: f, reason: collision with root package name */
    public int f321369f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f321368e = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321367d = obj;
        this.f321369f |= Integer.MIN_VALUE;
        return g.a(this.f321368e, null, this);
    }
}
