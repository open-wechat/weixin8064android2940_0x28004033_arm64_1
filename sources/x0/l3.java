package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f418853d;

    /* renamed from: e, reason: collision with root package name */
    public long f418854e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f418855f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m3 f418856g;

    /* renamed from: h, reason: collision with root package name */
    public int f418857h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(m3 m3Var, Continuation continuation) {
        super(continuation);
        this.f418856g = m3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418855f = obj;
        this.f418857h |= Integer.MIN_VALUE;
        return this.f418856g.c(0.0f, this);
    }
}
