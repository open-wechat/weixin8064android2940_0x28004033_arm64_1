package wi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f392230d;

    /* renamed from: e */
    public Object f392231e;

    /* renamed from: f */
    public /* synthetic */ Object f392232f;

    /* renamed from: g */
    public final /* synthetic */ l f392233g;

    /* renamed from: h */
    public int f392234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l lVar, Continuation continuation) {
        super(continuation);
        this.f392233g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f392232f = obj;
        this.f392234h |= Integer.MIN_VALUE;
        return this.f392233g.g(null, this);
    }
}
