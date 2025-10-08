package tt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f366946d;

    /* renamed from: e */
    public /* synthetic */ Object f366947e;

    /* renamed from: f */
    public final /* synthetic */ n f366948f;

    /* renamed from: g */
    public int f366949g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, Continuation continuation) {
        super(continuation);
        this.f366948f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f366947e = obj;
        this.f366949g |= Integer.MIN_VALUE;
        return this.f366948f.c(this);
    }
}
