package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f204870d;

    /* renamed from: e, reason: collision with root package name */
    public Object f204871e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f204872f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f204873g;

    /* renamed from: h, reason: collision with root package name */
    public int f204874h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i1 i1Var, Continuation continuation) {
        super(continuation);
        this.f204873g = i1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f204872f = obj;
        this.f204874h |= Integer.MIN_VALUE;
        return i1.e4(this.f204873g, null, this);
    }
}
