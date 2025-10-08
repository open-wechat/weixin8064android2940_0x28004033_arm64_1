package fq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f232788d;

    /* renamed from: e */
    public final /* synthetic */ t0 f232789e;

    /* renamed from: f */
    public int f232790f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, Continuation continuation) {
        super(continuation);
        this.f232789e = t0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232788d = obj;
        this.f232790f |= Integer.MIN_VALUE;
        return this.f232789e.c(false, null, this);
    }
}
