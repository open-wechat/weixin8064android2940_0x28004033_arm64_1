package i85;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f268392d;

    /* renamed from: e, reason: collision with root package name */
    public int f268393e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f268394f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f268395g;

    /* renamed from: h, reason: collision with root package name */
    public int f268396h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f268395g = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f268394f = obj;
        this.f268396h |= Integer.MIN_VALUE;
        return this.f268395g.a(0, this);
    }
}
