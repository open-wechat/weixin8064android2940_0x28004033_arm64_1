package qq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f339081d;

    /* renamed from: e, reason: collision with root package name */
    public Object f339082e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f339083f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f339084g;

    /* renamed from: h, reason: collision with root package name */
    public int f339085h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f339084g = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f339083f = obj;
        this.f339085h |= Integer.MIN_VALUE;
        return h0.Ca(this.f339084g, this);
    }
}
