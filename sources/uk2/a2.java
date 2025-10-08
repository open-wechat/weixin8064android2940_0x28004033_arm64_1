package uk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f373601d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f373602e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f373603f;

    /* renamed from: g, reason: collision with root package name */
    public int f373604g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f373603f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373602e = obj;
        this.f373604g |= Integer.MIN_VALUE;
        return this.f373603f.j(null, null, null, null, false, this);
    }
}
