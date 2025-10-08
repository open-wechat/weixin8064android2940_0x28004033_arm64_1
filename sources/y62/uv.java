package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class uv extends vh5.d {

    /* renamed from: d */
    public Object f431937d;

    /* renamed from: e */
    public Object f431938e;

    /* renamed from: f */
    public /* synthetic */ Object f431939f;

    /* renamed from: g */
    public final /* synthetic */ vv f431940g;

    /* renamed from: h */
    public int f431941h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv(vv vvVar, Continuation continuation) {
        super(continuation);
        this.f431940g = vvVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431939f = obj;
        this.f431941h |= Integer.MIN_VALUE;
        return this.f431940g.emit(null, this);
    }
}
