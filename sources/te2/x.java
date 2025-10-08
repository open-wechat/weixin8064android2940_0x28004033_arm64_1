package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f364102d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f364103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f364104f;

    /* renamed from: g, reason: collision with root package name */
    public int f364105g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(l0 l0Var, Continuation continuation) {
        super(continuation);
        this.f364104f = l0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f364103e = obj;
        this.f364105g |= Integer.MIN_VALUE;
        return this.f364104f.d(null, this);
    }
}
