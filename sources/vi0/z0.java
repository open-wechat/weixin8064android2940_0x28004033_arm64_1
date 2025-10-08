package vi0;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f382122d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f382123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f382124f;

    /* renamed from: g, reason: collision with root package name */
    public int f382125g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(i1 i1Var, Continuation continuation) {
        super(continuation);
        this.f382124f = i1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f382123e = obj;
        this.f382125g |= Integer.MIN_VALUE;
        return this.f382124f.a(null, this);
    }
}
