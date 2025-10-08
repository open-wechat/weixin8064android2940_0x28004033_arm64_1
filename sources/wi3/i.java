package wi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f392239d;

    /* renamed from: e */
    public int f392240e;

    /* renamed from: f */
    public boolean f392241f;

    /* renamed from: g */
    public /* synthetic */ Object f392242g;

    /* renamed from: h */
    public final /* synthetic */ l f392243h;

    /* renamed from: i */
    public int f392244i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Continuation continuation) {
        super(continuation);
        this.f392243h = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f392242g = obj;
        this.f392244i |= Integer.MIN_VALUE;
        return this.f392243h.j(0, false, this);
    }
}
