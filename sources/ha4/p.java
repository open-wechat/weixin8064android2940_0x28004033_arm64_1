package ha4;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f260333d;

    /* renamed from: e, reason: collision with root package name */
    public Object f260334e;

    /* renamed from: f, reason: collision with root package name */
    public Object f260335f;

    /* renamed from: g, reason: collision with root package name */
    public Object f260336g;

    /* renamed from: h, reason: collision with root package name */
    public int f260337h;

    /* renamed from: i, reason: collision with root package name */
    public int f260338i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f260339m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u f260340n;

    /* renamed from: o, reason: collision with root package name */
    public int f260341o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, Continuation continuation) {
        super(continuation);
        this.f260340n = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260339m = obj;
        this.f260341o |= Integer.MIN_VALUE;
        return u.a(this.f260340n, null, this);
    }
}
