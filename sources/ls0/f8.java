package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class f8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299582d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299583e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f299584f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q9 f299585g;

    /* renamed from: h, reason: collision with root package name */
    public int f299586h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(q9 q9Var, Continuation continuation) {
        super(continuation);
        this.f299585g = q9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299584f = obj;
        this.f299586h |= Integer.MIN_VALUE;
        return this.f299585g.w(null, this);
    }
}
