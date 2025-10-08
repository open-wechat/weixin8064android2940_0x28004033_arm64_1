package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public long f299819d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f299820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g5 f299821f;

    /* renamed from: g, reason: collision with root package name */
    public int f299822g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f299821f = g5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299820e = obj;
        this.f299822g |= Integer.MIN_VALUE;
        return g5.c(this.f299821f, this);
    }
}
