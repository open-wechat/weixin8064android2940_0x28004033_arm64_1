package bk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h1 extends vh5.d {

    /* renamed from: d */
    public Object f16712d;

    /* renamed from: e */
    public /* synthetic */ Object f16713e;

    /* renamed from: f */
    public final /* synthetic */ n1 f16714f;

    /* renamed from: g */
    public int f16715g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(n1 n1Var, Continuation continuation) {
        super(continuation);
        this.f16714f = n1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f16713e = obj;
        this.f16715g |= Integer.MIN_VALUE;
        return n1.s1(this.f16714f, this);
    }
}
