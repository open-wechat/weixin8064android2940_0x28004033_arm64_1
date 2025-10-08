package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class z1 extends vh5.d {

    /* renamed from: d */
    public Object f297861d;

    /* renamed from: e */
    public /* synthetic */ Object f297862e;

    /* renamed from: f */
    public final /* synthetic */ c2 f297863f;

    /* renamed from: g */
    public int f297864g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f297863f = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297862e = obj;
        this.f297864g |= Integer.MIN_VALUE;
        return this.f297863f.a(0, 0, this);
    }
}
