package qe2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f336248d;

    /* renamed from: e, reason: collision with root package name */
    public int f336249e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f336250f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z2 f336251g;

    /* renamed from: h, reason: collision with root package name */
    public int f336252h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f336251g = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f336250f = obj;
        this.f336252h |= Integer.MIN_VALUE;
        return this.f336251g.M3(0, this);
    }
}
