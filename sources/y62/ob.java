package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ob extends vh5.d {

    /* renamed from: d */
    public Object f431405d;

    /* renamed from: e */
    public Object f431406e;

    /* renamed from: f */
    public float f431407f;

    /* renamed from: g */
    public /* synthetic */ Object f431408g;

    /* renamed from: h */
    public final /* synthetic */ ub f431409h;

    /* renamed from: i */
    public int f431410i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(ub ubVar, Continuation continuation) {
        super(continuation);
        this.f431409h = ubVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431408g = obj;
        this.f431410i |= Integer.MIN_VALUE;
        return this.f431409h.Q3(null, null, this);
    }
}
