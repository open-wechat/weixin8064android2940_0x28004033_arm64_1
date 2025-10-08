package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282512d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282513e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282515g;

    /* renamed from: h, reason: collision with root package name */
    public int f282516h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282515g = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282514f = obj;
        this.f282516h |= Integer.MIN_VALUE;
        return this.f282515g.i0(null, null, this);
    }
}
