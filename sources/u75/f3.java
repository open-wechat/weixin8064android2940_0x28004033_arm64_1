package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370945d;

    /* renamed from: e, reason: collision with root package name */
    public int f370946e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f370947f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c4 f370948g;

    /* renamed from: h, reason: collision with root package name */
    public int f370949h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(c4 c4Var, Continuation continuation) {
        super(continuation);
        this.f370948g = c4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370947f = obj;
        this.f370949h |= Integer.MIN_VALUE;
        return this.f370948g.c(0, null, null, this);
    }
}
