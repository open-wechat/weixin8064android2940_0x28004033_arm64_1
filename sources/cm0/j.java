package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f25075d;

    /* renamed from: e */
    public Object f25076e;

    /* renamed from: f */
    public /* synthetic */ Object f25077f;

    /* renamed from: g */
    public final /* synthetic */ p f25078g;

    /* renamed from: h */
    public int f25079h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Continuation continuation) {
        super(continuation);
        this.f25078g = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25077f = obj;
        this.f25079h |= Integer.MIN_VALUE;
        return this.f25078g.o(null, this);
    }
}
