package vi0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f382047d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f382048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f382049f;

    /* renamed from: g, reason: collision with root package name */
    public int f382050g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(t0 t0Var, Continuation continuation) {
        super(continuation);
        this.f382049f = t0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f382048e = obj;
        this.f382050g |= Integer.MIN_VALUE;
        return this.f382049f.a(null, this);
    }
}
