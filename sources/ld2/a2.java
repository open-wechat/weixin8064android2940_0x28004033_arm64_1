package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class a2 extends vh5.d {

    /* renamed from: d */
    public Object f297558d;

    /* renamed from: e */
    public /* synthetic */ Object f297559e;

    /* renamed from: f */
    public final /* synthetic */ c2 f297560f;

    /* renamed from: g */
    public int f297561g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f297560f = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297559e = obj;
        this.f297561g |= Integer.MIN_VALUE;
        return this.f297560f.e(null, this);
    }
}
