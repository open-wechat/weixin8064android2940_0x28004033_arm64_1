package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299573d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299574e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f299575f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g5 f299576g;

    /* renamed from: h, reason: collision with root package name */
    public int f299577h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299576g = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299575f = obj;
        this.f299577h |= Integer.MIN_VALUE;
        return this.f299576g.j(null, this);
    }
}
