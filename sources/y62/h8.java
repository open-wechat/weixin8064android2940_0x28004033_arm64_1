package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430807d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f430808e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k8 f430809f;

    /* renamed from: g, reason: collision with root package name */
    public int f430810g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(k8 k8Var, Continuation continuation) {
        super(continuation);
        this.f430809f = k8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430808e = obj;
        this.f430810g |= Integer.MIN_VALUE;
        return this.f430809f.N3(0, null, 0L, this);
    }
}
