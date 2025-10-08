package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14253d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14254e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14255f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f14256g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p1 f14257h;

    /* renamed from: i, reason: collision with root package name */
    public int f14258i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14257h = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14256g = obj;
        this.f14258i |= Integer.MIN_VALUE;
        return this.f14257h.e(null, null, this);
    }
}
