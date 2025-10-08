package pq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f329829d;

    /* renamed from: e, reason: collision with root package name */
    public Object f329830e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f329831f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f329832g;

    /* renamed from: h, reason: collision with root package name */
    public int f329833h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f329832g = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f329831f = obj;
        this.f329833h |= Integer.MIN_VALUE;
        return this.f329832g.D(this);
    }
}
