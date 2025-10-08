package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f431076d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431077e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f431078f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n4 f431079g;

    /* renamed from: h, reason: collision with root package name */
    public int f431080h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(n4 n4Var, Continuation continuation) {
        super(continuation);
        this.f431079g = n4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431078f = obj;
        this.f431080h |= Integer.MIN_VALUE;
        return n4.a(this.f431079g, this);
    }
}
