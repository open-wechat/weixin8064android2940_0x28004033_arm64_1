package ir0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f272101d;

    /* renamed from: e, reason: collision with root package name */
    public Object f272102e;

    /* renamed from: f, reason: collision with root package name */
    public long f272103f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f272104g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f272105h;

    /* renamed from: i, reason: collision with root package name */
    public int f272106i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Continuation continuation) {
        super(continuation);
        this.f272105h = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272104g = obj;
        this.f272106i |= Integer.MIN_VALUE;
        return this.f272105h.c(null, this);
    }
}
