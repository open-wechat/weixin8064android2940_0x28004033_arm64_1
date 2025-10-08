package kd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f288497d;

    /* renamed from: e, reason: collision with root package name */
    public Object f288498e;

    /* renamed from: f, reason: collision with root package name */
    public Object f288499f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f288500g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f288501h;

    /* renamed from: i, reason: collision with root package name */
    public int f288502i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(g0 g0Var, Continuation continuation) {
        super(continuation);
        this.f288501h = g0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f288500g = obj;
        this.f288502i |= Integer.MIN_VALUE;
        return this.f288501h.d(this);
    }
}
