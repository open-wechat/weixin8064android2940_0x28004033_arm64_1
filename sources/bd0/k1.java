package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14323d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14324e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f14325f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p1 f14326g;

    /* renamed from: h, reason: collision with root package name */
    public int f14327h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14326g = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14325f = obj;
        this.f14327h |= Integer.MIN_VALUE;
        return this.f14326g.t(null, null, null, null, null, this);
    }
}
