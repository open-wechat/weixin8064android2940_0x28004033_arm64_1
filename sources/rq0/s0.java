package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348320d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f348321e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f348322f;

    /* renamed from: g, reason: collision with root package name */
    public int f348323g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var, Continuation continuation) {
        super(continuation);
        this.f348322f = u0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348321e = obj;
        this.f348323g |= Integer.MIN_VALUE;
        return u0.P3(this.f348322f, false, this);
    }
}
