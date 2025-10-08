package tt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f366941d;

    /* renamed from: e */
    public /* synthetic */ Object f366942e;

    /* renamed from: f */
    public final /* synthetic */ n f366943f;

    /* renamed from: g */
    public int f366944g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, Continuation continuation) {
        super(continuation);
        this.f366943f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f366942e = obj;
        this.f366944g |= Integer.MIN_VALUE;
        return this.f366943f.b(this);
    }
}
