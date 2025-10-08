package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f217433d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217434e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217435f;

    /* renamed from: g, reason: collision with root package name */
    public Object f217436g;

    /* renamed from: h, reason: collision with root package name */
    public Object f217437h;

    /* renamed from: i, reason: collision with root package name */
    public long f217438i;

    /* renamed from: m, reason: collision with root package name */
    public long f217439m;

    /* renamed from: n, reason: collision with root package name */
    public int f217440n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f217441o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w8 f217442p;

    /* renamed from: q, reason: collision with root package name */
    public int f217443q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(w8 w8Var, Continuation continuation) {
        super(continuation);
        this.f217442p = w8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217441o = obj;
        this.f217443q |= Integer.MIN_VALUE;
        return this.f217442p.ma(0L, null, 0, 0L, null, null, this);
    }
}
