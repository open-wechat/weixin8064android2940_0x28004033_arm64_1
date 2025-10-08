package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299746d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299747e;

    /* renamed from: f, reason: collision with root package name */
    public Object f299748f;

    /* renamed from: g, reason: collision with root package name */
    public Object f299749g;

    /* renamed from: h, reason: collision with root package name */
    public Object f299750h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f299751i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g5 f299752m;

    /* renamed from: n, reason: collision with root package name */
    public int f299753n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299752m = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299751i = obj;
        this.f299753n |= Integer.MIN_VALUE;
        return this.f299752m.n(null, this);
    }
}
