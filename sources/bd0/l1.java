package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14330d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14331e;

    /* renamed from: f, reason: collision with root package name */
    public int f14332f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f14333g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p1 f14334h;

    /* renamed from: i, reason: collision with root package name */
    public int f14335i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14334h = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14333g = obj;
        this.f14335i |= Integer.MIN_VALUE;
        return this.f14334h.v(null, null, null, null, null, 0, this);
    }
}
