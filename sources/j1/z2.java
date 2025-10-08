package j1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z2 extends vh5.d {

    /* renamed from: d */
    public Object f275898d;

    /* renamed from: e */
    public Object f275899e;

    /* renamed from: f */
    public /* synthetic */ Object f275900f;

    /* renamed from: g */
    public final /* synthetic */ a3 f275901g;

    /* renamed from: h */
    public int f275902h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(a3 a3Var, Continuation continuation) {
        super(continuation);
        this.f275901g = a3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f275900f = obj;
        this.f275902h |= Integer.MIN_VALUE;
        return this.f275901g.q(null, this);
    }
}
