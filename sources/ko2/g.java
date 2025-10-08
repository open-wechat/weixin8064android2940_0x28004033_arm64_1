package ko2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f292621d;

    /* renamed from: e */
    public Object f292622e;

    /* renamed from: f */
    public /* synthetic */ Object f292623f;

    /* renamed from: g */
    public final /* synthetic */ k f292624g;

    /* renamed from: h */
    public int f292625h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Continuation continuation) {
        super(continuation);
        this.f292624g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292623f = obj;
        this.f292625h |= Integer.MIN_VALUE;
        return this.f292624g.b(null, null, this);
    }
}
