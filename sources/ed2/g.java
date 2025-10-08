package ed2;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f220506d;

    /* renamed from: e */
    public Object f220507e;

    /* renamed from: f */
    public Object f220508f;

    /* renamed from: g */
    public /* synthetic */ Object f220509g;

    /* renamed from: h */
    public final /* synthetic */ h f220510h;

    /* renamed from: i */
    public int f220511i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f220510h = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f220509g = obj;
        this.f220511i |= Integer.MIN_VALUE;
        return this.f220510h.a(null, null, this);
    }
}
