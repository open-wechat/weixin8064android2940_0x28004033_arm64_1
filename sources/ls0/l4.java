package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299787d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f299788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g5 f299789f;

    /* renamed from: g, reason: collision with root package name */
    public int f299790g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299789f = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299788e = obj;
        this.f299790g |= Integer.MIN_VALUE;
        return this.f299789f.o(this);
    }
}
