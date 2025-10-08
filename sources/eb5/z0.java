package eb5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class z0 extends vh5.d {

    /* renamed from: d */
    public float f220377d;

    /* renamed from: e */
    public /* synthetic */ Object f220378e;

    /* renamed from: f */
    public final /* synthetic */ a1 f220379f;

    /* renamed from: g */
    public int f220380g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f220379f = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f220378e = obj;
        this.f220380g |= Integer.MIN_VALUE;
        return this.f220379f.h(0L, false, null, this);
    }
}
