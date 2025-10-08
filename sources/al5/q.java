package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f4240d;

    /* renamed from: e */
    public Object f4241e;

    /* renamed from: f */
    public Object f4242f;

    /* renamed from: g */
    public /* synthetic */ Object f4243g;

    /* renamed from: h */
    public final /* synthetic */ r f4244h;

    /* renamed from: i */
    public int f4245i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(continuation);
        this.f4244h = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f4243g = obj;
        this.f4245i |= Integer.MIN_VALUE;
        return this.f4244h.emit(null, this);
    }
}
