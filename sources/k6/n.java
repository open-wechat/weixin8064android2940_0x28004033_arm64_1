package k6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286558d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286559e;

    /* renamed from: f, reason: collision with root package name */
    public Object f286560f;

    /* renamed from: g, reason: collision with root package name */
    public Object f286561g;

    /* renamed from: h, reason: collision with root package name */
    public Object f286562h;

    /* renamed from: i, reason: collision with root package name */
    public Object f286563i;

    /* renamed from: m, reason: collision with root package name */
    public Object f286564m;

    /* renamed from: n, reason: collision with root package name */
    public Object f286565n;

    /* renamed from: o, reason: collision with root package name */
    public Object f286566o;

    /* renamed from: p, reason: collision with root package name */
    public Object f286567p;

    /* renamed from: q, reason: collision with root package name */
    public int f286568q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f286569r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p f286570s;

    /* renamed from: t, reason: collision with root package name */
    public int f286571t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(continuation);
        this.f286570s = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286569r = obj;
        this.f286571t |= Integer.MIN_VALUE;
        return p.a(this.f286570s, null, 0, this);
    }
}
