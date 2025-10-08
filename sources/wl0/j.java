package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f393348d;

    /* renamed from: e */
    public Object f393349e;

    /* renamed from: f */
    public /* synthetic */ Object f393350f;

    /* renamed from: g */
    public final /* synthetic */ t f393351g;

    /* renamed from: h */
    public int f393352h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(t tVar, Continuation continuation) {
        super(continuation);
        this.f393351g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393350f = obj;
        this.f393352h |= Integer.MIN_VALUE;
        return this.f393351g.n(null, null, null, null, this);
    }
}
