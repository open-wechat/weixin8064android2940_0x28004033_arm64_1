package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z0 extends vh5.d {

    /* renamed from: d */
    public Object f297857d;

    /* renamed from: e */
    public /* synthetic */ Object f297858e;

    /* renamed from: f */
    public final /* synthetic */ e1 f297859f;

    /* renamed from: g */
    public int f297860g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f297859f = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297858e = obj;
        this.f297860g |= Integer.MIN_VALUE;
        return this.f297859f.e(null, this);
    }
}
