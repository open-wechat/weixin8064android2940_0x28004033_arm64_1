package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348027d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348028e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f348029f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f348030g;

    /* renamed from: h, reason: collision with root package name */
    public int f348031h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(y8 y8Var, Continuation continuation) {
        super(continuation);
        this.f348030g = y8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348029f = obj;
        this.f348031h |= Integer.MIN_VALUE;
        return this.f348030g.Q3(null, this);
    }
}
