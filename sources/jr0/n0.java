package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282743d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282744e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282745f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f282746g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z7 f282747h;

    /* renamed from: i, reason: collision with root package name */
    public int f282748i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282747h = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282746g = obj;
        this.f282748i |= Integer.MIN_VALUE;
        return this.f282747h.r(this);
    }
}
