package g02;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f234620d;

    /* renamed from: e, reason: collision with root package name */
    public Object f234621e;

    /* renamed from: f, reason: collision with root package name */
    public Object f234622f;

    /* renamed from: g, reason: collision with root package name */
    public Object f234623g;

    /* renamed from: h, reason: collision with root package name */
    public Object f234624h;

    /* renamed from: i, reason: collision with root package name */
    public Object f234625i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f234626m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f234627n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f234628o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f234629p;

    /* renamed from: q, reason: collision with root package name */
    public int f234630q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(continuation);
        this.f234629p = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234628o = obj;
        this.f234630q |= Integer.MIN_VALUE;
        return this.f234629p.S3(null, null, false, null, false, this);
    }
}
