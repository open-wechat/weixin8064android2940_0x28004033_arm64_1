package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class xe extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f432157d;

    /* renamed from: e, reason: collision with root package name */
    public Object f432158e;

    /* renamed from: f, reason: collision with root package name */
    public Object f432159f;

    /* renamed from: g, reason: collision with root package name */
    public Object f432160g;

    /* renamed from: h, reason: collision with root package name */
    public long f432161h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f432162i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f432163m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ze f432164n;

    /* renamed from: o, reason: collision with root package name */
    public int f432165o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(ze zeVar, Continuation continuation) {
        super(continuation);
        this.f432164n = zeVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f432163m = obj;
        this.f432165o |= Integer.MIN_VALUE;
        return this.f432164n.U3(this);
    }
}
