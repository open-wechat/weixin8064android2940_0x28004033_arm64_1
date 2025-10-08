package tw;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f367311d;

    /* renamed from: e, reason: collision with root package name */
    public Object f367312e;

    /* renamed from: f, reason: collision with root package name */
    public Object f367313f;

    /* renamed from: g, reason: collision with root package name */
    public Object f367314g;

    /* renamed from: h, reason: collision with root package name */
    public Object f367315h;

    /* renamed from: i, reason: collision with root package name */
    public Object f367316i;

    /* renamed from: m, reason: collision with root package name */
    public int f367317m;

    /* renamed from: n, reason: collision with root package name */
    public int f367318n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f367319o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w f367320p;

    /* renamed from: q, reason: collision with root package name */
    public int f367321q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(w wVar, Continuation continuation) {
        super(continuation);
        this.f367320p = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f367319o = obj;
        this.f367321q |= Integer.MIN_VALUE;
        return w.a(this.f367320p, null, null, 0, 0, null, false, null, this);
    }
}
