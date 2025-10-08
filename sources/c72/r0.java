package c72;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r0 extends vh5.d {

    /* renamed from: d */
    public Object f20146d;

    /* renamed from: e */
    public Object f20147e;

    /* renamed from: f */
    public Object f20148f;

    /* renamed from: g */
    public /* synthetic */ Object f20149g;

    /* renamed from: h */
    public final /* synthetic */ y0 f20150h;

    /* renamed from: i */
    public int f20151i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f20150h = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f20149g = obj;
        this.f20151i |= Integer.MIN_VALUE;
        return this.f20150h.d(null, this);
    }
}
