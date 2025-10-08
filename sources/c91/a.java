package c91;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f21001d;

    /* renamed from: e, reason: collision with root package name */
    public Object f21002e;

    /* renamed from: f, reason: collision with root package name */
    public Object f21003f;

    /* renamed from: g, reason: collision with root package name */
    public Object f21004g;

    /* renamed from: h, reason: collision with root package name */
    public long f21005h;

    /* renamed from: i, reason: collision with root package name */
    public long f21006i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f21007m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f21008n;

    /* renamed from: o, reason: collision with root package name */
    public int f21009o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f21008n = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f21007m = obj;
        this.f21009o |= Integer.MIN_VALUE;
        return c.h(this.f21008n, this);
    }
}
