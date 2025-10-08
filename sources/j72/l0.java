package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278250d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278251e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f278252f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f278253g;

    /* renamed from: h, reason: collision with root package name */
    public int f278254h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f278253g = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278252f = obj;
        this.f278254h |= Integer.MIN_VALUE;
        return v0.e(this.f278253g, null, null, this);
    }
}
