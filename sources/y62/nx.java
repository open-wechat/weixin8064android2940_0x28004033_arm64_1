package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class nx extends vh5.d {

    /* renamed from: d */
    public Object f431376d;

    /* renamed from: e */
    public Object f431377e;

    /* renamed from: f */
    public /* synthetic */ Object f431378f;

    /* renamed from: g */
    public final /* synthetic */ sx f431379g;

    /* renamed from: h */
    public int f431380h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx(sx sxVar, Continuation continuation) {
        super(continuation);
        this.f431379g = sxVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431378f = obj;
        this.f431380h |= Integer.MIN_VALUE;
        return sx.N3(this.f431379g, 0, this);
    }
}
