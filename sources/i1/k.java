package i1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f266128d;

    /* renamed from: e */
    public /* synthetic */ Object f266129e;

    /* renamed from: f */
    public final /* synthetic */ r f266130f;

    /* renamed from: g */
    public int f266131g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, Continuation continuation) {
        super(continuation);
        this.f266130f = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f266129e = obj;
        this.f266131g |= Integer.MIN_VALUE;
        return this.f266130f.a(this);
    }
}
