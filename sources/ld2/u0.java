package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u0 extends vh5.d {

    /* renamed from: d */
    public Object f297802d;

    /* renamed from: e */
    public Object f297803e;

    /* renamed from: f */
    public Object f297804f;

    /* renamed from: g */
    public /* synthetic */ Object f297805g;

    /* renamed from: h */
    public final /* synthetic */ v0 f297806h;

    /* renamed from: i */
    public int f297807i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f297806h = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297805g = obj;
        this.f297807i |= Integer.MIN_VALUE;
        return this.f297806h.Q3(null, this);
    }
}
