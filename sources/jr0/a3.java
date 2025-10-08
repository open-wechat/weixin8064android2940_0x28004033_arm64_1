package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282430d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282431e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282432f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282433g;

    /* renamed from: h, reason: collision with root package name */
    public int f282434h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282433g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282432f = obj;
        this.f282434h |= Integer.MIN_VALUE;
        return this.f282433g.T(null, null, this);
    }
}
