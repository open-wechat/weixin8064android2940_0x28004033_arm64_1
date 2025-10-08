package g02;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f234612d;

    /* renamed from: e, reason: collision with root package name */
    public Object f234613e;

    /* renamed from: f, reason: collision with root package name */
    public Object f234614f;

    /* renamed from: g, reason: collision with root package name */
    public Object f234615g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f234616h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f234617i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f234618m;

    /* renamed from: n, reason: collision with root package name */
    public int f234619n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Continuation continuation) {
        super(continuation);
        this.f234618m = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234617i = obj;
        this.f234619n |= Integer.MIN_VALUE;
        return p.P3(this.f234618m, null, null, this);
    }
}
