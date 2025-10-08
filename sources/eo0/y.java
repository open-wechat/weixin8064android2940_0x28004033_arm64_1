package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y extends vh5.d {

    /* renamed from: d */
    public Object f222449d;

    /* renamed from: e */
    public Object f222450e;

    /* renamed from: f */
    public /* synthetic */ Object f222451f;

    /* renamed from: g */
    public final /* synthetic */ a0 f222452g;

    /* renamed from: h */
    public int f222453h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f222452g = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222451f = obj;
        this.f222453h |= Integer.MIN_VALUE;
        return this.f222452g.a(null, this);
    }
}
