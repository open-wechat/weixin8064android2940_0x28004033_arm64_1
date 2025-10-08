package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f418831d;

    /* renamed from: e */
    public /* synthetic */ Object f418832e;

    /* renamed from: f */
    public final /* synthetic */ n f418833f;

    /* renamed from: g */
    public int f418834g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Continuation continuation) {
        super(continuation);
        this.f418833f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418832e = obj;
        this.f418834g |= Integer.MIN_VALUE;
        return this.f418833f.a(null, 0.0f, this);
    }
}
