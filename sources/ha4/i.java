package ha4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public int f260301d;

    /* renamed from: e */
    public /* synthetic */ Object f260302e;

    /* renamed from: f */
    public final /* synthetic */ j f260303f;

    /* renamed from: g */
    public int f260304g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f260303f = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260302e = obj;
        this.f260304g |= Integer.MIN_VALUE;
        return this.f260303f.c(null, 0, 0, this);
    }
}
