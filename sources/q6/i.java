package q6;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f333443d;

    /* renamed from: e */
    public Object f333444e;

    /* renamed from: f */
    public Object f333445f;

    /* renamed from: g */
    public /* synthetic */ Object f333446g;

    /* renamed from: h */
    public final /* synthetic */ j f333447h;

    /* renamed from: i */
    public int f333448i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f333447h = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f333446g = obj;
        this.f333448i |= Integer.MIN_VALUE;
        return j.d(this.f333447h, null, null, null, null, this);
    }
}
