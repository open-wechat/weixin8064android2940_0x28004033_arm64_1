package nt0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f314192d;

    /* renamed from: e */
    public final /* synthetic */ h1 f314193e;

    /* renamed from: f */
    public int f314194f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, Continuation continuation) {
        super(continuation);
        this.f314193e = h1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f314192d = obj;
        this.f314194f |= Integer.MIN_VALUE;
        return this.f314193e.a(null, null, this);
    }
}
