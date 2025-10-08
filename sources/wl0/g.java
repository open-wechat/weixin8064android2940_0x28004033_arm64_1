package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f393337d;

    /* renamed from: e */
    public boolean f393338e;

    /* renamed from: f */
    public /* synthetic */ Object f393339f;

    /* renamed from: g */
    public final /* synthetic */ t f393340g;

    /* renamed from: h */
    public int f393341h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t tVar, Continuation continuation) {
        super(continuation);
        this.f393340g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393339f = obj;
        this.f393341h |= Integer.MIN_VALUE;
        return this.f393340g.M(false, this);
    }
}
