package kd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f288459d;

    /* renamed from: e, reason: collision with root package name */
    public Object f288460e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f288461f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f288462g;

    /* renamed from: h, reason: collision with root package name */
    public int f288463h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, Continuation continuation) {
        super(continuation);
        this.f288462g = g0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f288461f = obj;
        this.f288463h |= Integer.MIN_VALUE;
        return this.f288462g.g(null, this);
    }
}
