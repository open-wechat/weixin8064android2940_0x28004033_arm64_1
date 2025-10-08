package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u extends vh5.d {

    /* renamed from: d */
    public Object f222435d;

    /* renamed from: e */
    public Object f222436e;

    /* renamed from: f */
    public Object f222437f;

    /* renamed from: g */
    public /* synthetic */ Object f222438g;

    /* renamed from: h */
    public final /* synthetic */ a0 f222439h;

    /* renamed from: i */
    public int f222440i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f222439h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222438g = obj;
        this.f222440i |= Integer.MIN_VALUE;
        return this.f222439h.b(null, null, this);
    }
}
