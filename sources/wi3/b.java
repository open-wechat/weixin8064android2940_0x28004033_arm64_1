package wi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f392221d;

    /* renamed from: e */
    public /* synthetic */ Object f392222e;

    /* renamed from: f */
    public final /* synthetic */ l f392223f;

    /* renamed from: g */
    public int f392224g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, Continuation continuation) {
        super(continuation);
        this.f392223f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f392222e = obj;
        this.f392224g |= Integer.MIN_VALUE;
        return this.f392223f.a(this);
    }
}
