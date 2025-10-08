package f83;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f227356d;

    /* renamed from: e, reason: collision with root package name */
    public Object f227357e;

    /* renamed from: f, reason: collision with root package name */
    public Object f227358f;

    /* renamed from: g, reason: collision with root package name */
    public Object f227359g;

    /* renamed from: h, reason: collision with root package name */
    public Object f227360h;

    /* renamed from: i, reason: collision with root package name */
    public Object f227361i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f227362m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ j f227363n;

    /* renamed from: o, reason: collision with root package name */
    public int f227364o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f227363n = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f227362m = obj;
        this.f227364o |= Integer.MIN_VALUE;
        return this.f227363n.c(null, this);
    }
}
