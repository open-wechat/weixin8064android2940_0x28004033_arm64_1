package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f299610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f299611e;

    /* renamed from: f, reason: collision with root package name */
    public int f299612f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var, Continuation continuation) {
        super(continuation);
        this.f299611e = l2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299610d = obj;
        this.f299612f |= Integer.MIN_VALUE;
        return this.f299611e.a(this);
    }
}
