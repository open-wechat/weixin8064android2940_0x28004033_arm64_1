package we2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f391419d;

    /* renamed from: e, reason: collision with root package name */
    public Object f391420e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f391421f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u0 f391422g;

    /* renamed from: h, reason: collision with root package name */
    public int f391423h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var, Continuation continuation) {
        super(continuation);
        this.f391422g = u0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f391421f = obj;
        this.f391423h |= Integer.MIN_VALUE;
        return this.f391422g.o(null, 0L, null, false, null, null, null, this);
    }
}
