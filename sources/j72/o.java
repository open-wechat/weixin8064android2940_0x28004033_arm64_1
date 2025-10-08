package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public Object f278281d;

    /* renamed from: e */
    public Object f278282e;

    /* renamed from: f */
    public /* synthetic */ Object f278283f;

    /* renamed from: g */
    public final /* synthetic */ q f278284g;

    /* renamed from: h */
    public int f278285h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Continuation continuation) {
        super(continuation);
        this.f278284g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278283f = obj;
        this.f278285h |= Integer.MIN_VALUE;
        return q.a(this.f278284g, null, this);
    }
}
