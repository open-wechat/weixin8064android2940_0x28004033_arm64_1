package bw;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f18549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f18550e;

    /* renamed from: f, reason: collision with root package name */
    public int f18551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f18550e = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f18549d = obj;
        this.f18551f |= Integer.MIN_VALUE;
        return d0.ga(this.f18550e, null, 0, this);
    }
}
