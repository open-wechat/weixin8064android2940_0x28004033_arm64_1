package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430788d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f430789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f430790f;

    /* renamed from: g, reason: collision with root package name */
    public int f430791g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(m1 m1Var, Continuation continuation) {
        super(continuation);
        this.f430790f = m1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430789e = obj;
        this.f430791g |= Integer.MIN_VALUE;
        return this.f430790f.O3(null, null, this);
    }
}
