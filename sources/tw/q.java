package tw;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f367378d;

    /* renamed from: e, reason: collision with root package name */
    public Object f367379e;

    /* renamed from: f, reason: collision with root package name */
    public Object f367380f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f367381g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f367382h;

    /* renamed from: i, reason: collision with root package name */
    public int f367383i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, Continuation continuation) {
        super(continuation);
        this.f367382h = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f367381g = obj;
        this.f367383i |= Integer.MIN_VALUE;
        return w.b(this.f367382h, null, this);
    }
}
