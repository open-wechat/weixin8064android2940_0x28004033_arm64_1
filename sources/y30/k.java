package y30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f428911d;

    /* renamed from: e, reason: collision with root package name */
    public Object f428912e;

    /* renamed from: f, reason: collision with root package name */
    public Object f428913f;

    /* renamed from: g, reason: collision with root package name */
    public Object f428914g;

    /* renamed from: h, reason: collision with root package name */
    public Object f428915h;

    /* renamed from: i, reason: collision with root package name */
    public long f428916i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f428917m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f428918n;

    /* renamed from: o, reason: collision with root package name */
    public int f428919o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Continuation continuation) {
        super(continuation);
        this.f428918n = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f428917m = obj;
        this.f428919o |= Integer.MIN_VALUE;
        return this.f428918n.Q3(null, this);
    }
}
