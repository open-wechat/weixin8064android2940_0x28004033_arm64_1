package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f393391d;

    /* renamed from: e */
    public Object f393392e;

    /* renamed from: f */
    public /* synthetic */ Object f393393f;

    /* renamed from: g */
    public final /* synthetic */ t f393394g;

    /* renamed from: h */
    public int f393395h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Continuation continuation) {
        super(continuation);
        this.f393394g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393393f = obj;
        this.f393395h |= Integer.MIN_VALUE;
        return this.f393394g.P(null, this);
    }
}
