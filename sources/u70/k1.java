package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370508d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370509e;

    /* renamed from: f, reason: collision with root package name */
    public Object f370510f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f370511g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k2 f370512h;

    /* renamed from: i, reason: collision with root package name */
    public int f370513i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(k2 k2Var, Continuation continuation) {
        super(continuation);
        this.f370512h = k2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370511g = obj;
        this.f370513i |= Integer.MIN_VALUE;
        return this.f370512h.F3(null, null, this);
    }
}
