package uk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f373885d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f373886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f373887f;

    /* renamed from: g, reason: collision with root package name */
    public int f373888g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f373887f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373886e = obj;
        this.f373888g |= Integer.MIN_VALUE;
        return this.f373887f.g(null, null, null, this);
    }
}
